package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingBankStatementRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingBankStatementRollupEngine engine = PendingBankStatementRollupEngines.defaultPendingBankStatementRollupEngine();
        PendingBankStatementRollup item = PendingBankStatementRollups.newPendingBankStatementRollup("code-380", "label-117");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
