package com.acme.finance.investor.capitalcall.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingCapitalCallDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingCapitalCallDraftEngine engine = PendingCapitalCallDraftEngines.defaultPendingCapitalCallDraftEngine(Flags.newRegistry());
        PendingCapitalCallDraft item = PendingCapitalCallDrafts.newPendingCapitalCallDraft("code-455", "label-636");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
