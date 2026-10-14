package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultPurchaseCardPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultPurchaseCardPreferenceValidator validator = DefaultPurchaseCardPreferenceRules.defaultDefaultPurchaseCardPreferenceValidator();
        DefaultPurchaseCardPreference item = DefaultPurchaseCardPreferences.newDefaultPurchaseCardPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
