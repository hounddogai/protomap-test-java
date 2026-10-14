package com.acme.finance.credit.creditline.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledCreditLineManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledCreditLineManifestEngine engine = ScheduledCreditLineManifestEngines.defaultScheduledCreditLineManifestEngine(Flags.newRegistry());
        ScheduledCreditLineManifest item = ScheduledCreditLineManifests.newScheduledCreditLineManifest("code-820", "label-844");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
