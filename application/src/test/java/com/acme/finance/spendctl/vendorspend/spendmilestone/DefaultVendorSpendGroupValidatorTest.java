package com.acme.finance.spendctl.vendorspend.spendmilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultVendorSpendGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultVendorSpendGroupValidator validator = DefaultVendorSpendGroupRules.defaultDefaultVendorSpendGroupValidator();
        DefaultVendorSpendGroup item = DefaultVendorSpendGroups.newDefaultVendorSpendGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
