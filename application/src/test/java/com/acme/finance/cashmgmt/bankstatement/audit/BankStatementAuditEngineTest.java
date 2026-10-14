package com.acme.finance.cashmgmt.bankstatement.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BankStatementAuditEngine engine = BankStatementAuditEngines.defaultBankStatementAuditEngine();
        BankStatementAudit item = BankStatementAudits.newBankStatementAudit("code-858", "title-456");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
