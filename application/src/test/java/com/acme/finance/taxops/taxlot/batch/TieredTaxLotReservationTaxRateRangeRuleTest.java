package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredTaxLotReservationTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        TieredTaxLotReservationTaxRateRangeRule rule = new TieredTaxLotReservationTaxRateRangeRule(8.0, 3678.7);
        TieredTaxLotReservation item = TieredTaxLotReservations.newTieredTaxLotReservation("x", "y");
        item.setTaxRate(3680.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
