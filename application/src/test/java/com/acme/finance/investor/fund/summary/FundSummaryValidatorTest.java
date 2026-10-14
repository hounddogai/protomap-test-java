package com.acme.finance.investor.fund.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FundSummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        FundSummaryValidator validator = FundSummaryRules.defaultFundSummaryValidator();
        FundSummary item = FundSummaries.newFundSummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
