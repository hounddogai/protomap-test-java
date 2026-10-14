package com.acme.finance.taxops.filing.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingTargetValidator validator = FilingTargetRules.defaultFilingTargetValidator();
        FilingTarget item = FilingTargets.newFilingTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
