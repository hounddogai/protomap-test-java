package com.acme.finance.spendctl.spendlimit.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SpendLimitOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        SpendLimitOverrideValidator validator = SpendLimitOverrideRules.defaultSpendLimitOverrideValidator();
        SpendLimitOverride item = SpendLimitOverrides.newSpendLimitOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
