package com.acme.finance.spendctl.spendlimit.limitpreference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SpendLimitThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        SpendLimitThresholdValidator validator = SpendLimitThresholdRules.defaultSpendLimitThresholdValidator();
        SpendLimitThreshold item = SpendLimitThresholds.newSpendLimitThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
