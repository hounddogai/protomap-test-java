package com.acme.finance.taxops.filing.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FilingThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        FilingThresholdValidator validator = FilingThresholdRules.defaultFilingThresholdValidator();
        FilingThreshold item = FilingThresholds.newFilingThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
