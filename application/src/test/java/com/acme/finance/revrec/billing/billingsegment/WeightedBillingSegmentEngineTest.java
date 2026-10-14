package com.acme.finance.revrec.billing.billingsegment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedBillingSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedBillingSegmentEngine engine = WeightedBillingSegmentEngines.defaultWeightedBillingSegmentEngine(Flags.newRegistry());
        WeightedBillingSegment item = WeightedBillingSegments.newWeightedBillingSegment("code-98", "label-501");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
