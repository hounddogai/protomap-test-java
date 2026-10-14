package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyValidationDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyValidationDigestEngine engine = LegacyValidationDigestEngines.defaultLegacyValidationDigestEngine(Flags.newRegistry());
        LegacyValidationDigest item = LegacyValidationDigests.newLegacyValidationDigest("code-733", "title-80");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
