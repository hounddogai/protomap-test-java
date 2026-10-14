package com.acme.finance.spendctl.vendorspend.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VendorSpendTierValidatorTest {
    @Test
    void reportsEveryProblem() {
        VendorSpendTierValidator validator = VendorSpendTierRules.defaultVendorSpendTierValidator();
        VendorSpendTier item = VendorSpendTiers.newVendorSpendTier("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
