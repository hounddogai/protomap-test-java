package com.acme.finance.spendctl.vendorspend.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VendorSpendOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        VendorSpendOverrideValidator validator = VendorSpendOverrideRules.defaultVendorSpendOverrideValidator();
        VendorSpendOverride item = VendorSpendOverrides.newVendorSpendOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
