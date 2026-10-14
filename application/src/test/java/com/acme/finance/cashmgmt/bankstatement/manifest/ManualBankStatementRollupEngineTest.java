package com.acme.finance.cashmgmt.bankstatement.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualBankStatementRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualBankStatementRollupEngine engine = ManualBankStatementRollupEngines.defaultManualBankStatementRollupEngine();
        ManualBankStatementRollup item = ManualBankStatementRollups.newManualBankStatementRollup("code-697", "name-423");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
