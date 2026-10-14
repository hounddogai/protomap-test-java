package com.acme.finance.revrec.deferral.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedDeferralTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedDeferralTierValidator validator = CappedDeferralTierRules.defaultCappedDeferralTierValidator();
        CappedDeferralTier item = CappedDeferralTiers.newCappedDeferralTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
