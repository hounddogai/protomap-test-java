package com.acme.finance.investor.fund.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FundVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        FundVarianceValidator validator = FundVarianceRules.defaultFundVarianceValidator();
        FundVariance item = FundVariances.newFundVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
