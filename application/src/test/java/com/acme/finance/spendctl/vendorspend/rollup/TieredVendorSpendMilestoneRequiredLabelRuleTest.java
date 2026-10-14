package com.acme.finance.spendctl.vendorspend.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredVendorSpendMilestoneRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        TieredVendorSpendMilestoneRequiredLabelRule rule = new TieredVendorSpendMilestoneRequiredLabelRule("tiered vendor spend milestone needs a value");
        TieredVendorSpendMilestone item = TieredVendorSpendMilestones.newTieredVendorSpendMilestone("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
