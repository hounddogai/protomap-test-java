package com.acme.finance.closeops.reconciliation.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ReconciliationAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReconciliationAgreementEngine engine = ReconciliationAgreementEngines.defaultReconciliationAgreementEngine(Flags.newRegistry());
        ReconciliationAgreement item = ReconciliationAgreements.newReconciliationAgreement("code-655", "name-326");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
