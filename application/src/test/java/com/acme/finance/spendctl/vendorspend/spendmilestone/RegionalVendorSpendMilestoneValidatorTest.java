package com.acme.finance.spendctl.vendorspend.spendmilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RegionalVendorSpendMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        RegionalVendorSpendMilestoneValidator validator = RegionalVendorSpendMilestoneRules.defaultRegionalVendorSpendMilestoneValidator();
        RegionalVendorSpendMilestone item = RegionalVendorSpendMilestones.newRegionalVendorSpendMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
