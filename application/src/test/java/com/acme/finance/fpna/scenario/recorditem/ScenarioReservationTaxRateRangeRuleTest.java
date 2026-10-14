package com.acme.finance.fpna.scenario.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioReservationTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        ScenarioReservationTaxRateRangeRule rule = new ScenarioReservationTaxRateRangeRule(1.4, 740.3);
        ScenarioReservation item = ScenarioReservations.newScenarioReservation("x", "y");
        item.setTaxRate(741.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
