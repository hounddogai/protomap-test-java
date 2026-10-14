package com.acme.finance.spendctl.vendorspend.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingVendorSpendBaselineRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        RollingVendorSpendBaselineRequiredTitleRule rule = new RollingVendorSpendBaselineRequiredTitleRule("rolling vendor spend baseline needs an entry");
        RollingVendorSpendBaseline item = RollingVendorSpendBaselines.newRollingVendorSpendBaseline("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
