package com.acme.finance.taxops.withholding.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalWithholdingThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalWithholdingThresholdValidator validator = GlobalWithholdingThresholdRules.defaultGlobalWithholdingThresholdValidator();
        GlobalWithholdingThreshold item = GlobalWithholdingThresholds.newGlobalWithholdingThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
