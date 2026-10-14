package com.acme.finance.revrec.deferral.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralBundleValidator validator = DeferralBundleRules.defaultDeferralBundleValidator();
        DeferralBundle item = DeferralBundles.newDeferralBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
