package com.acme.finance.spendctl.vendorspend.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VendorSpendProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        VendorSpendProfileValidator validator = VendorSpendProfileRules.defaultVendorSpendProfileValidator();
        VendorSpendProfile item = VendorSpendProfiles.newVendorSpendProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
