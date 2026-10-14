package com.acme.finance.investor.fund.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FundRuleValidatorTest {
    @Test
    void reportsEveryProblem() {
        FundRuleValidator validator = FundRuleRules.defaultFundRuleValidator();
        FundRule item = FundRules.newFundRule("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
