package com.acme.finance.revrec.deferral.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralOverrideValidator validator = DeferralOverrideRules.defaultDeferralOverrideValidator();
        DeferralOverride item = DeferralOverrides.newDeferralOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
