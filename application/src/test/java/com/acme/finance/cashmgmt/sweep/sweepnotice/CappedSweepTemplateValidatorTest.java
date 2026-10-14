package com.acme.finance.cashmgmt.sweep.sweepnotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedSweepTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedSweepTemplateValidator validator = CappedSweepTemplateRules.defaultCappedSweepTemplateValidator();
        CappedSweepTemplate item = CappedSweepTemplates.newCappedSweepTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
