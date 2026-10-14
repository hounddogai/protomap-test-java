package com.acme.finance.spendctl.vendorspend.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendProfileExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        VendorSpendProfileExposureRangeRule rule = new VendorSpendProfileExposureRangeRule(6.8, 442.6);
        VendorSpendProfile item = VendorSpendProfiles.newVendorSpendProfile("x", "y");
        item.setExposure(444.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
