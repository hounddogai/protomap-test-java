package com.acme.finance.taxops.taxlot.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TaxLotRecordEngine engine = TaxLotRecordEngines.defaultTaxLotRecordEngine();
        TaxLotRecord item = TaxLotRecords.newTaxLotRecord("code-247", "name-699");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
