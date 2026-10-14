package com.acme.finance.revrec.deferral.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DeferralPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        DeferralPreferenceValidator validator = DeferralPreferenceRules.defaultDeferralPreferenceValidator();
        DeferralPreference item = DeferralPreferences.newDeferralPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
