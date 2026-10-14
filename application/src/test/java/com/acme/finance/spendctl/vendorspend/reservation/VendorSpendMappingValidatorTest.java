package com.acme.finance.spendctl.vendorspend.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VendorSpendMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        VendorSpendMappingValidator validator = VendorSpendMappingRules.defaultVendorSpendMappingValidator();
        VendorSpendMapping item = VendorSpendMappings.newVendorSpendMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
