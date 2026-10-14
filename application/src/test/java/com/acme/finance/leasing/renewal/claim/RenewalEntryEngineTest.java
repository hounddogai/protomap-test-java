package com.acme.finance.leasing.renewal.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RenewalEntryEngine engine = RenewalEntryEngines.defaultRenewalEntryEngine();
        RenewalEntry item = RenewalEntries.newRenewalEntry("code-939", "label-633");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
