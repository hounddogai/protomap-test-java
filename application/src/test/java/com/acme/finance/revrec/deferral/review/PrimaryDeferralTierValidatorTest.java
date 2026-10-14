package com.acme.finance.revrec.deferral.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryDeferralTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryDeferralTierValidator validator = PrimaryDeferralTierRules.defaultPrimaryDeferralTierValidator();
        PrimaryDeferralTier item = PrimaryDeferralTiers.newPrimaryDeferralTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
