package com.acme.finance.revrec.standaloneprice.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StandalonePriceSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StandalonePriceSummaryEngine engine = StandalonePriceSummaryEngines.defaultStandalonePriceSummaryEngine(Flags.newRegistry());
        StandalonePriceSummary item = StandalonePriceSummaries.newStandalonePriceSummary("code-536", "name-946");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
