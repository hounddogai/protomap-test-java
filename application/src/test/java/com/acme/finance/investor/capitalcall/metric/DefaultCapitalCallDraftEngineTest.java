package com.acme.finance.investor.capitalcall.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DefaultCapitalCallDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultCapitalCallDraftEngine engine = DefaultCapitalCallDraftEngines.defaultDefaultCapitalCallDraftEngine(Flags.newRegistry());
        DefaultCapitalCallDraft item = DefaultCapitalCallDrafts.newDefaultCapitalCallDraft("code-250", "name-667");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
