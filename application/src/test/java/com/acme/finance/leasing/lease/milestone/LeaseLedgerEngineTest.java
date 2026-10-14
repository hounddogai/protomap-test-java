package com.acme.finance.leasing.lease.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LeaseLedgerEngine engine = LeaseLedgerEngines.defaultLeaseLedgerEngine();
        LeaseLedger item = LeaseLedgers.newLeaseLedger("code-25", "name-562");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
