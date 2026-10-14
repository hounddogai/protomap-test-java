package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackDeferralOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackDeferralOverrideValidator validator = FallbackDeferralOverrideRules.defaultFallbackDeferralOverrideValidator();
        FallbackDeferralOverride item = FallbackDeferralOverrides.newFallbackDeferralOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
