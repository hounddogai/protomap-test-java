package com.acme.finance.fpna.scenario.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioScheduleNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        ScenarioScheduleNotesLengthRule rule = new ScenarioScheduleNotesLengthRule(16);
        ScenarioSchedule item = ScenarioSchedules.newScenarioSchedule("x", "y");
        item.setNotes("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
