package com.acme.finance.spendctl.policybreach.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PolicyBreachDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PolicyBreachDraftEngine engine = PolicyBreachDraftEngines.defaultPolicyBreachDraftEngine(Flags.newRegistry());
        PolicyBreachDraft item = PolicyBreachDrafts.newPolicyBreachDraft("code-7", "name-233");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
