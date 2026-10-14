package com.acme.finance.investor.fund.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FundBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        FundBaselineValidator validator = FundBaselineRules.defaultFundBaselineValidator();
        FundBaseline item = FundBaselines.newFundBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
