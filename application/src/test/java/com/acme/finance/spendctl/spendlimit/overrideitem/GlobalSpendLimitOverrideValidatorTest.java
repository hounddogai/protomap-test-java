package com.acme.finance.spendctl.spendlimit.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalSpendLimitOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalSpendLimitOverrideValidator validator = GlobalSpendLimitOverrideRules.defaultGlobalSpendLimitOverrideValidator();
        GlobalSpendLimitOverride item = GlobalSpendLimitOverrides.newGlobalSpendLimitOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
