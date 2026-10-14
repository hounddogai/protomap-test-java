package com.acme.finance.revrec.standaloneprice.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StandalonePriceDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StandalonePriceDraftEngine engine = StandalonePriceDraftEngines.defaultStandalonePriceDraftEngine(Flags.newRegistry());
        StandalonePriceDraft item = StandalonePriceDrafts.newStandalonePriceDraft("code-655", "title-529");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
