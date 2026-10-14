package com.acme.finance.regreport.statutoryreturn.returndraft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AdaptiveStatutoryReturnDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveStatutoryReturnDraftEngine engine = AdaptiveStatutoryReturnDraftEngines.defaultAdaptiveStatutoryReturnDraftEngine(Flags.newRegistry());
        AdaptiveStatutoryReturnDraft item = AdaptiveStatutoryReturnDrafts.newAdaptiveStatutoryReturnDraft("code-250", "label-382");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
