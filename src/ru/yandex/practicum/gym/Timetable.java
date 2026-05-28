package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    /* как это хранить??? */
    private final Map<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable;

    public Timetable() {
        timetable = new HashMap<>();
        for (DayOfWeek day : DayOfWeek.values()) {
            timetable.put(day, new TreeMap<>());
        }
    }

    public void addNewTrainingSession(TrainingSession trainingSession) {
        //сохраняем занятие в расписании
        DayOfWeek day = trainingSession.getDayOfWeek();
        TimeOfDay time = trainingSession.getTimeOfDay();
        TreeMap<TimeOfDay, List<TrainingSession>> daySessions = timetable.get(day);

        List<TrainingSession> timeSessions = daySessions.get(time);

        if (timeSessions == null) {
            timeSessions = new ArrayList<>();
            daySessions.put(time, timeSessions);
        }

        timeSessions.add(trainingSession);
    }

    public List<TrainingSession> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        //как реализовать, тоже непонятно, но сложность должна быть О(1)
        List<TrainingSession> returnSchedule = new ArrayList<>();
        TreeMap<TimeOfDay, List<TrainingSession>> daySchedule = timetable.get(dayOfWeek);

        for (List<TrainingSession> sessions : daySchedule.values()) {
            returnSchedule.addAll(sessions);
        }

        return returnSchedule;
    }


    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        //как реализовать, тоже непонятно, но сложность должна быть О(1)
        List<TrainingSession> returnSchedule = new ArrayList<>();
        TreeMap<TimeOfDay, List<TrainingSession>> daySchedule = timetable.get(dayOfWeek);
        List<TrainingSession> trainingSessions = daySchedule.get(timeOfDay);

        if (trainingSessions != null) {
            returnSchedule.addAll(trainingSessions);
        }

        return returnSchedule;
    }

    public List<CounterOfTrainings> getCountByCoaches() {
        Map<Coach, Integer> coachesMap = new HashMap<>();
        List<CounterOfTrainings> returnCounterList = new ArrayList<>();

        for (TreeMap<TimeOfDay, List<TrainingSession>> daySchedule : timetable.values()) {
            for (List<TrainingSession> trainingSessionList : daySchedule.values()) {
                for (TrainingSession trainingSession : trainingSessionList) {
                    Coach currentCoach = trainingSession.getCoach();

                    if (!coachesMap.containsKey(currentCoach)) {
                        coachesMap.put(currentCoach, 1);
                    } else {
                        Integer trainingsCount = coachesMap.get(currentCoach);
                        coachesMap.put(currentCoach, ++trainingsCount);
                    }
                }
            }
        }

        for (Map.Entry<Coach, Integer> entry : coachesMap.entrySet()) {
            CounterOfTrainings counter = new CounterOfTrainings(entry.getKey(), entry.getValue());
            returnCounterList.add(counter);
        }

        returnCounterList.sort(new Comparator<CounterOfTrainings>() {
            @Override
            public int compare(CounterOfTrainings o1, CounterOfTrainings o2) {
                return Integer.compare(o2.getTrainingsCount(), o1.getTrainingsCount());
            }
        });

        return returnCounterList;
    }
}
