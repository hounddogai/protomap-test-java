package com.acme.finance.fpna.driver.driveragreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientDriverDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientDriverDigestEngine engine = LenientDriverDigestEngines.defaultLenientDriverDigestEngine(Flags.newRegistry());
        LenientDriverDigest item = LenientDriverDigests.newLenientDriverDigest("code-203", "title-489");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
