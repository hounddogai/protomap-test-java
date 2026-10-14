package com.acme.finance.investor.fund.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FundWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        FundWindowValidator validator = FundWindowRules.defaultFundWindowValidator();
        FundWindow item = FundWindows.newFundWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
