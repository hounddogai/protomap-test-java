package com.acme.finance.spendctl.vendorspend.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredVendorSpendThresholdRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        TieredVendorSpendThresholdRequiredNameRule rule = new TieredVendorSpendThresholdRequiredNameRule("tiered vendor spend threshold needs this field");
        TieredVendorSpendThreshold item = TieredVendorSpendThresholds.newTieredVendorSpendThreshold("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
