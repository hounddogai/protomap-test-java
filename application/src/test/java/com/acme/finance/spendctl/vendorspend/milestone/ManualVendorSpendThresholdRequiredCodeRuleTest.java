package com.acme.finance.spendctl.vendorspend.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualVendorSpendThresholdRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ManualVendorSpendThresholdRequiredCodeRule rule = new ManualVendorSpendThresholdRequiredCodeRule("manual vendor spend threshold needs a value");
        ManualVendorSpendThreshold item = ManualVendorSpendThresholds.newManualVendorSpendThreshold("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
