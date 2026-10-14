package com.acme.finance.cashmgmt.liquidity.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledLiquidityProfileRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        ScheduledLiquidityProfileRequiredInvoiceRefRule rule = new ScheduledLiquidityProfileRequiredInvoiceRefRule("scheduled liquidity profile needs this field");
        ScheduledLiquidityProfile item = ScheduledLiquidityProfiles.newScheduledLiquidityProfile("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
