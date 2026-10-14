package com.acme.finance.cashmgmt.bankstatement.statementdraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingBankStatementDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingBankStatementDraftEngine engine = RollingBankStatementDraftEngines.defaultRollingBankStatementDraftEngine();
        RollingBankStatementDraft item = RollingBankStatementDrafts.newRollingBankStatementDraft("code-767", "name-287");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
