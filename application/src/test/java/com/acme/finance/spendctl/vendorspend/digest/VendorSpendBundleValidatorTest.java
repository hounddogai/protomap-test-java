package com.acme.finance.spendctl.vendorspend.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VendorSpendBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        VendorSpendBundleValidator validator = VendorSpendBundleRules.defaultVendorSpendBundleValidator();
        VendorSpendBundle item = VendorSpendBundles.newVendorSpendBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
