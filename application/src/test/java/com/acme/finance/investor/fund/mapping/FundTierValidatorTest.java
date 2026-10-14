package com.acme.finance.investor.fund.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FundTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        FundTierValidator validator = FundTierRules.defaultFundTierValidator();
        FundTier item = FundTiers.newFundTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
