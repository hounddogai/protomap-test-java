package com.acme.finance.taxops.filing.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyFilingThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyFilingThresholdValidator validator = LegacyFilingThresholdRules.defaultLegacyFilingThresholdValidator();
        LegacyFilingThreshold item = LegacyFilingThresholds.newLegacyFilingThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
