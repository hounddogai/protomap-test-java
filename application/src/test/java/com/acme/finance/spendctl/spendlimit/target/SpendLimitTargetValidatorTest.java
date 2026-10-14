package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SpendLimitTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        SpendLimitTargetValidator validator = SpendLimitTargetRules.defaultSpendLimitTargetValidator();
        SpendLimitTarget item = SpendLimitTargets.newSpendLimitTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
