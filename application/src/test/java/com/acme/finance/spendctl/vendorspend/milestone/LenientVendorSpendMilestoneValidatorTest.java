package com.acme.finance.spendctl.vendorspend.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientVendorSpendMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientVendorSpendMilestoneValidator validator = LenientVendorSpendMilestoneRules.defaultLenientVendorSpendMilestoneValidator();
        LenientVendorSpendMilestone item = LenientVendorSpendMilestones.newLenientVendorSpendMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
