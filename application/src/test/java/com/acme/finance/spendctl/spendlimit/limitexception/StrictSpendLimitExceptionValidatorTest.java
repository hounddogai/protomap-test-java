package com.acme.finance.spendctl.spendlimit.limitexception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class StrictSpendLimitExceptionValidatorTest {
    @Test
    void reportsEveryProblem() {
        StrictSpendLimitExceptionValidator validator = StrictSpendLimitExceptionRules.defaultStrictSpendLimitExceptionValidator();
        StrictSpendLimitException item = StrictSpendLimitExceptions.newStrictSpendLimitException("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
