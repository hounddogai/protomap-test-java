package com.acme.finance.cashmgmt.liquidity.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledLiquidityProfileInvoiceRefLengthRuleTest {
    @Test
    void flagsALongInvoiceRef() {
        ScheduledLiquidityProfileInvoiceRefLengthRule rule = new ScheduledLiquidityProfileInvoiceRefLengthRule(120);
        ScheduledLiquidityProfile item = ScheduledLiquidityProfiles.newScheduledLiquidityProfile("x", "y");
        item.setInvoiceRef("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setInvoiceRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
