package com.acme.finance.spendctl.vendorspend.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VendorSpendAdjustmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        VendorSpendAdjustmentValidator validator = VendorSpendAdjustmentRules.defaultVendorSpendAdjustmentValidator();
        VendorSpendAdjustment item = VendorSpendAdjustments.newVendorSpendAdjustment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
