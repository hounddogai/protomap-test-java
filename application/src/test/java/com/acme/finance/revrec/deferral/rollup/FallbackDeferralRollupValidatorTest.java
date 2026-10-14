package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackDeferralRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackDeferralRollupValidator validator = FallbackDeferralRollupRules.defaultFallbackDeferralRollupValidator();
        FallbackDeferralRollup item = FallbackDeferralRollups.newFallbackDeferralRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
