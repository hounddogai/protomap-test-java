package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RenewalTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RenewalTargetEngine engine = RenewalTargetEngines.defaultRenewalTargetEngine(Flags.newRegistry());
        RenewalTarget item = RenewalTargets.newRenewalTarget("code-446", "title-795");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
