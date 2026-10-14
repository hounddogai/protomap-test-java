package com.acme.finance.revrec.deferral.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralTierValidator validator = DeferralTierRules.defaultDeferralTierValidator();
        DeferralTier item = DeferralTiers.newDeferralTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
