package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalProvisionBaselineEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalProvisionBaselineEngine engine = GlobalProvisionBaselineEngines.defaultGlobalProvisionBaselineEngine(Flags.newRegistry());
        GlobalProvisionBaseline item = GlobalProvisionBaselines.newGlobalProvisionBaseline("code-249", "title-466");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
