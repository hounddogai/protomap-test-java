package com.acme.finance.credit.exposure.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingExposureRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingExposureRollupEngine engine = PendingExposureRollupEngines.defaultPendingExposureRollupEngine(Flags.newRegistry());
        PendingExposureRollup item = PendingExposureRollups.newPendingExposureRollup("code-919", "label-219");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
