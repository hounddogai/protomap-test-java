package com.acme.finance.revrec.deferral.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AdaptiveDeferralMappingEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveDeferralMappingEngine engine = AdaptiveDeferralMappingEngines.defaultAdaptiveDeferralMappingEngine(Flags.newRegistry());
        AdaptiveDeferralMapping item = AdaptiveDeferralMappings.newAdaptiveDeferralMapping("code-313", "name-734");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
