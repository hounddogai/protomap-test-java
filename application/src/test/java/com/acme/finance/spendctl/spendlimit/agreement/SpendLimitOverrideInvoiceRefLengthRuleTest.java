package com.acme.finance.spendctl.spendlimit.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SpendLimitOverrideInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        SpendLimitOverrideInvoiceRefLengthRule rule = new SpendLimitOverrideInvoiceRefLengthRule(16);
        SpendLimitOverride item = SpendLimitOverrides.newSpendLimitOverride("x", "y");
        item.setInvoiceRef("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
