package com.acme.finance.credit.limitbreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LimitBreachDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LimitBreachDraftEngine engine = LimitBreachDraftEngines.defaultLimitBreachDraftEngine(Flags.newRegistry());
        LimitBreachDraft item = LimitBreachDrafts.newLimitBreachDraft("code-574", "title-584");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
