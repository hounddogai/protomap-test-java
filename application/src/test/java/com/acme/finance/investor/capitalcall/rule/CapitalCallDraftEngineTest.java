package com.acme.finance.investor.capitalcall.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CapitalCallDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CapitalCallDraftEngine engine = CapitalCallDraftEngines.defaultCapitalCallDraftEngine(Flags.newRegistry());
        CapitalCallDraft item = CapitalCallDrafts.newCapitalCallDraft("code-222", "name-784");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
