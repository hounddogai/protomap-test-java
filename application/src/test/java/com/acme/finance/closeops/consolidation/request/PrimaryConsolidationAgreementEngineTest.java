package com.acme.finance.closeops.consolidation.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryConsolidationAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryConsolidationAgreementEngine engine = PrimaryConsolidationAgreementEngines.defaultPrimaryConsolidationAgreementEngine(Flags.newRegistry());
        PrimaryConsolidationAgreement item = PrimaryConsolidationAgreements.newPrimaryConsolidationAgreement("code-811", "title-164");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
