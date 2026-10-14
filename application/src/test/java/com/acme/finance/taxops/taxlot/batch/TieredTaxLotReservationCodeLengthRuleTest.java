package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredTaxLotReservationCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TieredTaxLotReservationCodeLengthRule rule = new TieredTaxLotReservationCodeLengthRule(3600);
        TieredTaxLotReservation item = TieredTaxLotReservations.newTieredTaxLotReservation("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
