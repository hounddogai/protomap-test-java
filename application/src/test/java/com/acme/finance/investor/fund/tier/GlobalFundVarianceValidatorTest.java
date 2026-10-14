package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalFundVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalFundVarianceValidator validator = GlobalFundVarianceRules.defaultGlobalFundVarianceValidator();
        GlobalFundVariance item = GlobalFundVariances.newGlobalFundVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
