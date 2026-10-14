package com.acme.finance.revrec.deferral.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DeferralDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DeferralDigestEngine engine = DeferralDigestEngines.defaultDeferralDigestEngine(Flags.newRegistry());
        DeferralDigest item = DeferralDigests.newDeferralDigest("code-849", "name-987");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
