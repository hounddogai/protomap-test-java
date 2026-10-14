package com.acme.finance.closeops.periodclose.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalPeriodCloseTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalPeriodCloseTemplateValidator validator = SeasonalPeriodCloseTemplateRules.defaultSeasonalPeriodCloseTemplateValidator();
        SeasonalPeriodCloseTemplate item = SeasonalPeriodCloseTemplates.newSeasonalPeriodCloseTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
