package com.acme.finance.spendctl.vendorspend.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalVendorSpendThresholdRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        GlobalVendorSpendThresholdRequiredLabelRule rule = new GlobalVendorSpendThresholdRequiredLabelRule("global vendor spend threshold needs this field");
        GlobalVendorSpendThreshold item = GlobalVendorSpendThresholds.newGlobalVendorSpendThreshold("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
