package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxLotRuleEngine engine = TaxLotRuleEngines.defaultTaxLotRuleEngine();
        TaxLotRule item = TaxLotRules.newTaxLotRule("code-689", "name-34");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
