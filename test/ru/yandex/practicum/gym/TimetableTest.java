package ru.yandex.practicum.gym;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.*;

public class TimetableTest {

    @Test
    void testGetTrainingSessionsForDaySingleSession() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        //Проверить, что за понедельник вернулось одно занятие
        List<TrainingSession> mondaySession = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        assertEquals(1, mondaySession.size(), "В понедельник должно быть одно занятие");
        //Проверить, что за вторник не вернулось занятий
        List<TrainingSession> tuesdaySession = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);
        assertEquals(0, tuesdaySession.size(), "Во вторник не должно быть занятий");
    }

    @Test
    void testGetTrainingSessionsForDayMultipleSessions() {
        Timetable timetable = new Timetable();

        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");

        Group groupAdult = new Group("Акробатика для взрослых", Age.ADULT, 90);
        TrainingSession thursdayAdultTrainingSession = new TrainingSession(groupAdult, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(20, 0));

        timetable.addNewTrainingSession(thursdayAdultTrainingSession);

        Group groupChild = new Group("Акробатика для детей", Age.CHILD, 60);
        TrainingSession mondayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));
        TrainingSession thursdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.THURSDAY, new TimeOfDay(13, 0));
        TrainingSession saturdayChildTrainingSession = new TrainingSession(groupChild, coach,
                DayOfWeek.SATURDAY, new TimeOfDay(10, 0));

        timetable.addNewTrainingSession(mondayChildTrainingSession);
        timetable.addNewTrainingSession(thursdayChildTrainingSession);
        timetable.addNewTrainingSession(saturdayChildTrainingSession);

        // Проверить, что за понедельник вернулось одно занятие
        List<TrainingSession> mondaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.MONDAY);
        assertEquals(1, mondaySessions.size(), "В понедельник должно быть одно занятие");
        // Проверить, что за четверг вернулось два занятия в правильном порядке: сначала в 13:00, потом в 20:00
        List<TrainingSession> thursdaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.THURSDAY);
        // Проверка, что в списке 2 тренировки
        assertEquals(2, thursdaySessions.size(), "В списке должно быть две тренировки");
        TrainingSession firstSession = thursdaySessions.get(0);
        TrainingSession secondSession = thursdaySessions.get(thursdaySessions.size() - 1);
        TimeOfDay timeOfDayOneAM = new TimeOfDay(13, 0);
        TimeOfDay timeOfDayEightPM = new TimeOfDay(20, 0);
        // Проверка, что первая тренировка по времени в 13 : 00
        assertEquals(timeOfDayOneAM, firstSession.getTimeOfDay(), "Первая тренировка должна быть в 13:00");
        // Проверка, что вторая тренировка по времени в 20 : 00
        assertEquals(timeOfDayEightPM, secondSession.getTimeOfDay(), "Вторая тренировка должна быть в 20:00");
        // Проверить, что за вторник не вернулось занятий
        List<TrainingSession> tuesdaySessions = timetable.getTrainingSessionsForDay(DayOfWeek.TUESDAY);
        assertEquals(0, tuesdaySessions.size(), "Во вторник не должно быть занятий");
    }

    @Test
    void testGetTrainingSessionsForDayAndTime() {
        Timetable timetable = new Timetable();

        Group group = new Group("Акробатика для детей", Age.CHILD, 60);
        Coach coach = new Coach("Васильев", "Николай", "Сергеевич");
        TrainingSession singleTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(13, 0));

        timetable.addNewTrainingSession(singleTrainingSession);

        //Проверить, что за понедельник в 13:00 вернулось одно занятие
        TimeOfDay thirteenHours = new TimeOfDay(13, 0);
        List<TrainingSession> mondaySessionsByThirteen = timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, thirteenHours);
        assertEquals(1, mondaySessionsByThirteen.size(), "В понедельник должна вернуться одна тренировка за 13:00");
        //Проверить, что за понедельник в 14:00 не вернулось занятий
        TimeOfDay fourteenHours = new TimeOfDay(14, 0);
        List<TrainingSession> mondaySessionsByFourteen = timetable.getTrainingSessionsForDayAndTime(DayOfWeek.MONDAY, fourteenHours);
        assertEquals(0, mondaySessionsByFourteen.size(), "В понедельник не должно быть тренировок в 14:00");
    }

    @Test
    void testGetCountByCoachesSingleCoach() {
        Timetable timetable = new Timetable();

        Group group = new Group("Брейк данс", Age.ADULT, 120);
        Coach coach = new Coach("Анисимов", "Андрей", "Васильевич");
        TrainingSession firstTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.MONDAY, new TimeOfDay(18, 0));
        TrainingSession secondTrainingSession = new TrainingSession(group, coach,
                DayOfWeek.WEDNESDAY, new TimeOfDay(18, 0));

        timetable.addNewTrainingSession(firstTrainingSession);
        timetable.addNewTrainingSession(secondTrainingSession);

        List<CounterOfTrainings> counterOfTrainings = timetable.getCountByCoaches();
        assertEquals(1, counterOfTrainings.size(), "Должен быть только один тренер");
        assertEquals("Анисимов", counterOfTrainings.get(0).getCoach().getSurname(), "Фамилия тренера должна быть Анисимов");
        assertEquals(2, counterOfTrainings.get(0).getTrainingsCount(), "Количество тренировок должно быть равно двум");
    }

    @Test
    void testGetCountByCoachesSortedByDescent() {
        Timetable timetable = new Timetable();

        Group group = new Group("Брейк данс", Age.ADULT, 120);
        Coach coachWithTwoSessions = new Coach("Анисимов", "Андрей", "Васильевич");
        TrainingSession firstTrainingSession = new TrainingSession(group, coachWithTwoSessions,
                DayOfWeek.MONDAY, new TimeOfDay(18, 0));
        TrainingSession secondTrainingSession = new TrainingSession(group, coachWithTwoSessions,
                DayOfWeek.WEDNESDAY, new TimeOfDay(18, 0));

        timetable.addNewTrainingSession(firstTrainingSession);
        timetable.addNewTrainingSession(secondTrainingSession);

        Coach coachWithSingleSession = new Coach("Федоров", "Андрей", "Анисимов");
        TrainingSession thirdTrainingSession = new TrainingSession(group, coachWithSingleSession,
                DayOfWeek.FRIDAY, new TimeOfDay(18, 0));

        timetable.addNewTrainingSession(thirdTrainingSession);

        List<CounterOfTrainings> counterOfTrainings = timetable.getCountByCoaches();
        assertEquals(2, counterOfTrainings.size(), "Должно быть два тренера");
        assertEquals(coachWithTwoSessions, counterOfTrainings.get(0).getCoach(), "Первый должен идти тренер с двумя тренировками");
        assertEquals(2, counterOfTrainings.get(0).getTrainingsCount(), "У Первого тренера должно быть две тренировки");
        assertEquals(coachWithSingleSession, counterOfTrainings.get(counterOfTrainings.size() - 1).getCoach(), "Второй по счету тренер должен идти с одной тренировкой");
    }

    @Test
    void testGetCountByCoachesEqualCounts() {
        Timetable timetable = new Timetable();

        Group group = new Group("Брейк данс", Age.ADULT, 120);
        Coach coachA = new Coach("Анисимов", "Андрей", "Васильевич");
        TrainingSession firstTrainingSessionA = new TrainingSession(group, coachA,
                DayOfWeek.MONDAY, new TimeOfDay(18, 0));
        TrainingSession secondTrainingSessionA = new TrainingSession(group, coachA,
                DayOfWeek.WEDNESDAY, new TimeOfDay(18, 0));

        timetable.addNewTrainingSession(firstTrainingSessionA);
        timetable.addNewTrainingSession(secondTrainingSessionA);


        Coach coachB = new Coach("Крекеров", "Андрей", "Васильевич");
        TrainingSession firstTrainingSessionB = new TrainingSession(group, coachB,
                DayOfWeek.FRIDAY, new TimeOfDay(18, 0));
        TrainingSession secondTrainingSessionB = new TrainingSession(group, coachB,
                DayOfWeek.SATURDAY, new TimeOfDay(18, 0));

        timetable.addNewTrainingSession(firstTrainingSessionB);
        timetable.addNewTrainingSession(secondTrainingSessionB);

        List<CounterOfTrainings> counterOfTrainings = timetable.getCountByCoaches();

        assertEquals(2, counterOfTrainings.size(), "Должно быть два тренера");
        assertEquals(2, counterOfTrainings.get(0).getTrainingsCount(), "У первого тренера должно быть две тренировки");
        assertEquals(2, counterOfTrainings.get(1).getTrainingsCount(), "У второго тренера должно быть две тренировки");
    }
}
