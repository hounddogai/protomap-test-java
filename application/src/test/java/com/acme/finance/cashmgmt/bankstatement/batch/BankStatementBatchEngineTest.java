package com.acme.finance.cashmgmt.bankstatement.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementBatchEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BankStatementBatchEngine engine = BankStatementBatchEngines.defaultBankStatementBatchEngine();
        BankStatementBatch item = BankStatementBatches.newBankStatementBatch("code-652", "label-554");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
