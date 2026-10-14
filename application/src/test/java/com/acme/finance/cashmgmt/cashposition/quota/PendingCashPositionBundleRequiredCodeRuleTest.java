package com.acme.finance.cashmgmt.cashposition.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingCashPositionBundleRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingCashPositionBundleRequiredCodeRule rule = new PendingCashPositionBundleRequiredCodeRule("pending cash position bundle needs a value");
        PendingCashPositionBundle item = PendingCashPositionBundles.newPendingCashPositionBundle("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
