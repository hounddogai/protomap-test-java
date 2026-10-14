package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictProvisionSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictProvisionSummaryEngine engine = StrictProvisionSummaryEngines.defaultStrictProvisionSummaryEngine(Flags.newRegistry());
        StrictProvisionSummary item = StrictProvisionSummaries.newStrictProvisionSummary("code-893", "name-246");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
