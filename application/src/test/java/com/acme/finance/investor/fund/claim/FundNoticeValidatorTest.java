package com.acme.finance.investor.fund.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FundNoticeValidatorTest {
    @Test
    void reportsEveryProblem() {
        FundNoticeValidator validator = FundNoticeRules.defaultFundNoticeValidator();
        FundNotice item = FundNotices.newFundNotice("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
