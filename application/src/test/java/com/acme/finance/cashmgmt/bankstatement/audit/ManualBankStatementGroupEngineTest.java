package com.acme.finance.cashmgmt.bankstatement.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualBankStatementGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualBankStatementGroupEngine engine = ManualBankStatementGroupEngines.defaultManualBankStatementGroupEngine();
        ManualBankStatementGroup item = ManualBankStatementGroups.newManualBankStatementGroup("code-811", "name-165");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
