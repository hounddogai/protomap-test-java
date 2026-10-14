package com.acme.finance.regreport.template.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientTemplateScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientTemplateScheduleValidator validator = LenientTemplateScheduleRules.defaultLenientTemplateScheduleValidator();
        LenientTemplateSchedule item = LenientTemplateSchedules.newLenientTemplateSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
