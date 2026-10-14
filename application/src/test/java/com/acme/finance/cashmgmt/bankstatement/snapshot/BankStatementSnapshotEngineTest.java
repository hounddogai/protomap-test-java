package com.acme.finance.cashmgmt.bankstatement.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementSnapshotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BankStatementSnapshotEngine engine = BankStatementSnapshotEngines.defaultBankStatementSnapshotEngine();
        BankStatementSnapshot item = BankStatementSnapshots.newBankStatementSnapshot("code-253", "title-759");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
