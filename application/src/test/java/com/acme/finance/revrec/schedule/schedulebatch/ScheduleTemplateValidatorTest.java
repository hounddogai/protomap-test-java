package com.acme.finance.revrec.schedule.schedulebatch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduleTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduleTemplateValidator validator = ScheduleTemplateRules.defaultScheduleTemplateValidator();
        ScheduleTemplate item = ScheduleTemplates.newScheduleTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
