package com.acme.finance.cashmgmt.bankstatement.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledBankStatementAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledBankStatementAgreementEngine engine = ScheduledBankStatementAgreementEngines.defaultScheduledBankStatementAgreementEngine();
        ScheduledBankStatementAgreement item = ScheduledBankStatementAgreements.newScheduledBankStatementAgreement("code-165", "label-52");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
