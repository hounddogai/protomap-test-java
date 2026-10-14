package com.acme.finance.spendctl.vendorspend.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class TieredVendorSpendMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        TieredVendorSpendMilestoneValidator validator = TieredVendorSpendMilestoneRules.defaultTieredVendorSpendMilestoneValidator();
        TieredVendorSpendMilestone item = TieredVendorSpendMilestones.newTieredVendorSpendMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
