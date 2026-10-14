package com.acme.finance.investor.nav.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class NavDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        NavDigestEngine engine = NavDigestEngines.defaultNavDigestEngine(Flags.newRegistry());
        NavDigest item = NavDigests.newNavDigest("code-877", "title-671");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
