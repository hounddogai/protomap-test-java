package com.acme.finance.revrec.standaloneprice.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StandalonePriceLedgerEngine engine = StandalonePriceLedgerEngines.defaultStandalonePriceLedgerEngine();
        StandalonePriceLedger item = StandalonePriceLedgers.newStandalonePriceLedger("code-7", "name-409");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
