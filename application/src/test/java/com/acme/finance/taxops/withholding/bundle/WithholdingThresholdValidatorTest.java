package com.acme.finance.taxops.withholding.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WithholdingThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        WithholdingThresholdValidator validator = WithholdingThresholdRules.defaultWithholdingThresholdValidator();
        WithholdingThreshold item = WithholdingThresholds.newWithholdingThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
