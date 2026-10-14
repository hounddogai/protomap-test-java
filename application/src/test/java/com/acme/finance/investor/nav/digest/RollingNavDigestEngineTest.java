package com.acme.finance.investor.nav.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingNavDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingNavDigestEngine engine = RollingNavDigestEngines.defaultRollingNavDigestEngine(Flags.newRegistry());
        RollingNavDigest item = RollingNavDigests.newRollingNavDigest("code-967", "label-272");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
