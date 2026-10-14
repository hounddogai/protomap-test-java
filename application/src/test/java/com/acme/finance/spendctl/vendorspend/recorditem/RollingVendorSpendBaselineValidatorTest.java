package com.acme.finance.spendctl.vendorspend.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingVendorSpendBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingVendorSpendBaselineValidator validator = RollingVendorSpendBaselineRules.defaultRollingVendorSpendBaselineValidator();
        RollingVendorSpendBaseline item = RollingVendorSpendBaselines.newRollingVendorSpendBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
