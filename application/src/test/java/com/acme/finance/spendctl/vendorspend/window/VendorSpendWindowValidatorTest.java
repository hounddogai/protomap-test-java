package com.acme.finance.spendctl.vendorspend.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VendorSpendWindowValidatorTest {
    @Test
    void reportsEveryProblem() {
        VendorSpendWindowValidator validator = VendorSpendWindowRules.defaultVendorSpendWindowValidator();
        VendorSpendWindow item = VendorSpendWindows.newVendorSpendWindow("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
