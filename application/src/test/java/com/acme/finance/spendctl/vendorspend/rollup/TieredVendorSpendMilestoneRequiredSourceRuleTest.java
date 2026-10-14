package com.acme.finance.spendctl.vendorspend.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredVendorSpendMilestoneRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        TieredVendorSpendMilestoneRequiredSourceRule rule = new TieredVendorSpendMilestoneRequiredSourceRule("tiered vendor spend milestone needs an entry");
        TieredVendorSpendMilestone item = TieredVendorSpendMilestones.newTieredVendorSpendMilestone("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
