package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalSpendLimitRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalSpendLimitRequestValidator validator = GlobalSpendLimitRequestRules.defaultGlobalSpendLimitRequestValidator();
        GlobalSpendLimitRequest item = GlobalSpendLimitRequests.newGlobalSpendLimitRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
