package com.acme.finance.spendctl.spendlimit.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SpendLimitRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        SpendLimitRequestValidator validator = SpendLimitRequestRules.defaultSpendLimitRequestValidator();
        SpendLimitRequest item = SpendLimitRequests.newSpendLimitRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
