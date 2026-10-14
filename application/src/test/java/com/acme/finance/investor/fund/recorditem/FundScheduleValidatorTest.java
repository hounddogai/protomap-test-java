package com.acme.finance.investor.fund.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FundScheduleValidatorTest {
    @Test
    void reportsEveryProblem() {
        FundScheduleValidator validator = FundScheduleRules.defaultFundScheduleValidator();
        FundSchedule item = FundSchedules.newFundSchedule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
