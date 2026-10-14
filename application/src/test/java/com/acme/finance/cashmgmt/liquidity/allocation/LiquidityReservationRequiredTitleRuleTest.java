package com.acme.finance.cashmgmt.liquidity.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityReservationRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        LiquidityReservationRequiredTitleRule rule = new LiquidityReservationRequiredTitleRule("liquidity reservation needs this field");
        LiquidityReservation item = LiquidityReservations.newLiquidityReservation("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
