package com.acme.finance.taxops.taxlot.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AdaptiveTaxLotDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveTaxLotDraftEngine engine = AdaptiveTaxLotDraftEngines.defaultAdaptiveTaxLotDraftEngine(Flags.newRegistry());
        AdaptiveTaxLotDraft item = AdaptiveTaxLotDrafts.newAdaptiveTaxLotDraft("code-767", "title-957");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
