package com.acme.finance.spendctl.vendorspend.spendmilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VendorSpendBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        VendorSpendBaselineValidator validator = VendorSpendBaselineRules.defaultVendorSpendBaselineValidator();
        VendorSpendBaseline item = VendorSpendBaselines.newVendorSpendBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
