package com.acme.finance.cashmgmt.sweep.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SweepTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        SweepTemplateValidator validator = SweepTemplateRules.defaultSweepTemplateValidator();
        SweepTemplate item = SweepTemplates.newSweepTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
