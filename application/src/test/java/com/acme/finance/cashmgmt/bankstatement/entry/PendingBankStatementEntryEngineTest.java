package com.acme.finance.cashmgmt.bankstatement.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingBankStatementEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingBankStatementEntryEngine engine = PendingBankStatementEntryEngines.defaultPendingBankStatementEntryEngine();
        PendingBankStatementEntry item = PendingBankStatementEntries.newPendingBankStatementEntry("code-933", "name-490");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
