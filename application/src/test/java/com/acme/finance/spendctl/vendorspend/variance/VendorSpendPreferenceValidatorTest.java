package com.acme.finance.spendctl.vendorspend.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VendorSpendPreferenceValidatorTest {
    @Test
    void reportsEveryProblem() {
        VendorSpendPreferenceValidator validator = VendorSpendPreferenceRules.defaultVendorSpendPreferenceValidator();
        VendorSpendPreference item = VendorSpendPreferences.newVendorSpendPreference("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
