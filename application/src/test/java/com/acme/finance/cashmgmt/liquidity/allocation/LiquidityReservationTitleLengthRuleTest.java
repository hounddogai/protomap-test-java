package com.acme.finance.cashmgmt.liquidity.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LiquidityReservationTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        LiquidityReservationTitleLengthRule rule = new LiquidityReservationTitleLengthRule(64);
        LiquidityReservation item = LiquidityReservations.newLiquidityReservation("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
