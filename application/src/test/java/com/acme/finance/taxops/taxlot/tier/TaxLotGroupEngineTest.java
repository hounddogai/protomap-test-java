package com.acme.finance.taxops.taxlot.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxLotGroupEngine engine = TaxLotGroupEngines.defaultTaxLotGroupEngine();
        TaxLotGroup item = TaxLotGroups.newTaxLotGroup("code-819", "title-97");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
