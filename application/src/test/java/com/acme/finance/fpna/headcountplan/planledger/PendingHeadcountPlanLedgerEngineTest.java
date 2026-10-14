package com.acme.finance.fpna.headcountplan.planledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingHeadcountPlanLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingHeadcountPlanLedgerEngine engine = PendingHeadcountPlanLedgerEngines.defaultPendingHeadcountPlanLedgerEngine(Flags.newRegistry());
        PendingHeadcountPlanLedger item = PendingHeadcountPlanLedgers.newPendingHeadcountPlanLedger("code-263", "title-858");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
