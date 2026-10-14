package com.acme.finance.investor.distribution.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DistributionRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DistributionRecordEngine engine = DistributionRecordEngines.defaultDistributionRecordEngine(Flags.newRegistry());
        DistributionRecord item = DistributionRecords.newDistributionRecord("code-578", "name-395");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
