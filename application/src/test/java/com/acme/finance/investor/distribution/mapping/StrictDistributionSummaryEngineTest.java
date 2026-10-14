package com.acme.finance.investor.distribution.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictDistributionSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictDistributionSummaryEngine engine = StrictDistributionSummaryEngines.defaultStrictDistributionSummaryEngine(Flags.newRegistry());
        StrictDistributionSummary item = StrictDistributionSummaries.newStrictDistributionSummary("code-5", "label-657");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
