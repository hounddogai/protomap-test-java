package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredTaxLotReservationScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        TieredTaxLotReservationScoreRangeRule rule = new TieredTaxLotReservationScoreRangeRule(1.8, 2201.6);
        TieredTaxLotReservation item = TieredTaxLotReservations.newTieredTaxLotReservation("x", "y");
        item.setScore(2203.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
