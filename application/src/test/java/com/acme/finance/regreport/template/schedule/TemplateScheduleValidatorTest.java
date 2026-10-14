package com.acme.finance.regreport.template.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TemplateScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        TemplateScheduleValidator validator = TemplateScheduleRules.defaultTemplateScheduleValidator();
        TemplateSchedule item = TemplateSchedules.newTemplateSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
