package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredTaxLotReservationTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        TieredTaxLotReservationTitleLengthRule rule = new TieredTaxLotReservationTitleLengthRule(255);
        TieredTaxLotReservation item = TieredTaxLotReservations.newTieredTaxLotReservation("x", "y");
        item.setTitle("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
