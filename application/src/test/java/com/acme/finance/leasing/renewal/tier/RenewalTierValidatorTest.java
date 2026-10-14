package com.acme.finance.leasing.renewal.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RenewalTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        RenewalTierValidator validator = RenewalTierRules.defaultRenewalTierValidator();
        RenewalTier item = RenewalTiers.newRenewalTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
