package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredTaxLotReservationRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TieredTaxLotReservationRequiredCodeRule rule = new TieredTaxLotReservationRequiredCodeRule("tiered tax lot reservation needs this field");
        TieredTaxLotReservation item = TieredTaxLotReservations.newTieredTaxLotReservation("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
