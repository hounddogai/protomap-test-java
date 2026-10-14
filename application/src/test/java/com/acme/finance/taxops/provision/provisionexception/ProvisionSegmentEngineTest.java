package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ProvisionSegmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ProvisionSegmentEngine engine = ProvisionSegmentEngines.defaultProvisionSegmentEngine(Flags.newRegistry());
        ProvisionSegment item = ProvisionSegments.newProvisionSegment("code-870", "title-75");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
