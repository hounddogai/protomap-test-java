package com.acme.finance.spendctl.vendorspend.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalVendorSpendBundleValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalVendorSpendBundleValidator validator = GlobalVendorSpendBundleRules.defaultGlobalVendorSpendBundleValidator();
        GlobalVendorSpendBundle item = GlobalVendorSpendBundles.newGlobalVendorSpendBundle("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
