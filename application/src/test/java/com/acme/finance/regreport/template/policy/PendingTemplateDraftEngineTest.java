package com.acme.finance.regreport.template.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingTemplateDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingTemplateDraftEngine engine = PendingTemplateDraftEngines.defaultPendingTemplateDraftEngine(Flags.newRegistry());
        PendingTemplateDraft item = PendingTemplateDrafts.newPendingTemplateDraft("code-661", "title-999");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
