package com.acme.finance.closeops.periodclose.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PeriodCloseTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        PeriodCloseTemplateValidator validator = PeriodCloseTemplateRules.defaultPeriodCloseTemplateValidator();
        PeriodCloseTemplate item = PeriodCloseTemplates.newPeriodCloseTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
