package com.acme.finance.spendctl.vendorspend.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualVendorSpendThresholdRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        ManualVendorSpendThresholdRequiredOwnerIdRule rule = new ManualVendorSpendThresholdRequiredOwnerIdRule("manual vendor spend threshold needs an entry");
        ManualVendorSpendThreshold item = ManualVendorSpendThresholds.newManualVendorSpendThreshold("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
