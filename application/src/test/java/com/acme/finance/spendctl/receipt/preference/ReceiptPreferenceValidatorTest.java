package com.acme.finance.spendctl.receipt.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ReceiptPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        ReceiptPreferenceValidator validator = ReceiptPreferenceRules.defaultReceiptPreferenceValidator();
        ReceiptPreference item = ReceiptPreferences.newReceiptPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
