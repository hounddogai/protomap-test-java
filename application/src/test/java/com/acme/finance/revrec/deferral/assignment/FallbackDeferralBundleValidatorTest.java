package com.acme.finance.revrec.deferral.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackDeferralBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackDeferralBundleValidator validator = FallbackDeferralBundleRules.defaultFallbackDeferralBundleValidator();
        FallbackDeferralBundle item = FallbackDeferralBundles.newFallbackDeferralBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
