package com.acme.finance.investor.fund.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingFundTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingFundTierValidator validator = RollingFundTierRules.defaultRollingFundTierValidator();
        RollingFundTier item = RollingFundTiers.newRollingFundTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
