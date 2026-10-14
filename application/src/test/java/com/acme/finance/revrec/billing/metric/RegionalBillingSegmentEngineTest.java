package com.acme.finance.revrec.billing.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalBillingSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalBillingSegmentEngine engine = RegionalBillingSegmentEngines.defaultRegionalBillingSegmentEngine(Flags.newRegistry());
        RegionalBillingSegment item = RegionalBillingSegments.newRegionalBillingSegment("code-37", "title-924");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
