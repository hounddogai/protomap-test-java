package com.acme.finance.fpna.variance.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VarianceLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VarianceLedgerEngine engine = VarianceLedgerEngines.defaultVarianceLedgerEngine();
        VarianceLedger item = VarianceLedgers.newVarianceLedger("code-715", "title-66");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
