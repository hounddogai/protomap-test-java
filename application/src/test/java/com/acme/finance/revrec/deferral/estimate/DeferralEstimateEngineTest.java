package com.acme.finance.revrec.deferral.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DeferralEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DeferralEstimateEngine engine = DeferralEstimateEngines.defaultDeferralEstimateEngine(Flags.newRegistry());
        DeferralEstimate item = DeferralEstimates.newDeferralEstimate("code-542", "title-134");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
