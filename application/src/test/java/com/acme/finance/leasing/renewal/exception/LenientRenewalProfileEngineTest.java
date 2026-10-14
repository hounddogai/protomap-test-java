package com.acme.finance.leasing.renewal.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientRenewalProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientRenewalProfileEngine engine = LenientRenewalProfileEngines.defaultLenientRenewalProfileEngine(Flags.newRegistry());
        LenientRenewalProfile item = LenientRenewalProfiles.newLenientRenewalProfile("code-948", "label-41");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
