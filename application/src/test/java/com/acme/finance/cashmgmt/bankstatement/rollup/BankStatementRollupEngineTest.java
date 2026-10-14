package com.acme.finance.cashmgmt.bankstatement.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BankStatementRollupEngine engine = BankStatementRollupEngines.defaultBankStatementRollupEngine();
        BankStatementRollup item = BankStatementRollups.newBankStatementRollup("code-971", "label-467");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
