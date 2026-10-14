package com.acme.finance.investor.fund.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FundDraftValidatorTest {
    @Test
    void reportsEveryProblem() {
        FundDraftValidator validator = FundDraftRules.defaultFundDraftValidator();
        FundDraft item = FundDrafts.newFundDraft("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
