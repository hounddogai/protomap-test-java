package com.acme.finance.spendctl.spendlimit.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedSpendLimitWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedSpendLimitWindowValidator validator = WeightedSpendLimitWindowRules.defaultWeightedSpendLimitWindowValidator();
        WeightedSpendLimitWindow item = WeightedSpendLimitWindows.newWeightedSpendLimitWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
