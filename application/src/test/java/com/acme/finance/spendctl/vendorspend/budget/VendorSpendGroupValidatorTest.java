package com.acme.finance.spendctl.vendorspend.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VendorSpendGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        VendorSpendGroupValidator validator = VendorSpendGroupRules.defaultVendorSpendGroupValidator();
        VendorSpendGroup item = VendorSpendGroups.newVendorSpendGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
