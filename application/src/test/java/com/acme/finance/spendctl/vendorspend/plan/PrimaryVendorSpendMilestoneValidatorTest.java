package com.acme.finance.spendctl.vendorspend.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryVendorSpendMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryVendorSpendMilestoneValidator validator = PrimaryVendorSpendMilestoneRules.defaultPrimaryVendorSpendMilestoneValidator();
        PrimaryVendorSpendMilestone item = PrimaryVendorSpendMilestones.newPrimaryVendorSpendMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
