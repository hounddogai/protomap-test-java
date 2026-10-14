package com.acme.finance.spendctl.vendorspend.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryVendorSpendRollupMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        PrimaryVendorSpendRollupMaximumRangeRule rule = new PrimaryVendorSpendRollupMaximumRangeRule(6.6, 974.5);
        PrimaryVendorSpendRollup item = PrimaryVendorSpendRollups.newPrimaryVendorSpendRollup("x", "y");
        item.setMaximum(976.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
