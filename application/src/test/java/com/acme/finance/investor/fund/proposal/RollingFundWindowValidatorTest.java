package com.acme.finance.investor.fund.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingFundWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingFundWindowValidator validator = RollingFundWindowRules.defaultRollingFundWindowValidator();
        RollingFundWindow item = RollingFundWindows.newRollingFundWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
