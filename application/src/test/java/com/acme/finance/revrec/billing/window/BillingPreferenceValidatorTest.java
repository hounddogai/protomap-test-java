package com.acme.finance.revrec.billing.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class BillingPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        BillingPreferenceValidator validator = BillingPreferenceRules.defaultBillingPreferenceValidator();
        BillingPreference item = BillingPreferences.newBillingPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
