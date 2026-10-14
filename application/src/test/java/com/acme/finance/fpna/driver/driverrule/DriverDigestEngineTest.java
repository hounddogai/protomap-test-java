package com.acme.finance.fpna.driver.driverrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DriverDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DriverDigestEngine engine = DriverDigestEngines.defaultDriverDigestEngine(Flags.newRegistry());
        DriverDigest item = DriverDigests.newDriverDigest("code-594", "label-78");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
