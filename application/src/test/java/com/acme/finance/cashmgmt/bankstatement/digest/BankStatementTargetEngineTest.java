package com.acme.finance.cashmgmt.bankstatement.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BankStatementTargetEngine engine = BankStatementTargetEngines.defaultBankStatementTargetEngine();
        BankStatementTarget item = BankStatementTargets.newBankStatementTarget("code-286", "name-318");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
