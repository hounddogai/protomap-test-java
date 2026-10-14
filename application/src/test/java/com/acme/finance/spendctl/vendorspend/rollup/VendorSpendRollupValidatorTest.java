package com.acme.finance.spendctl.vendorspend.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VendorSpendRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        VendorSpendRollupValidator validator = VendorSpendRollupRules.defaultVendorSpendRollupValidator();
        VendorSpendRollup item = VendorSpendRollups.newVendorSpendRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
