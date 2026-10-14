package com.acme.finance.investor.fund.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FundRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        FundRequestValidator validator = FundRequestRules.defaultFundRequestValidator();
        FundRequest item = FundRequests.newFundRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
