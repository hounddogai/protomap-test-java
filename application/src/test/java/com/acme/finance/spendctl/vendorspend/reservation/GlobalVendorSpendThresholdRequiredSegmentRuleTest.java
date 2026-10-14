package com.acme.finance.spendctl.vendorspend.reservation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalVendorSpendThresholdRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        GlobalVendorSpendThresholdRequiredSegmentRule rule = new GlobalVendorSpendThresholdRequiredSegmentRule("global vendor spend threshold needs this field");
        GlobalVendorSpendThreshold item = GlobalVendorSpendThresholds.newGlobalVendorSpendThreshold("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
