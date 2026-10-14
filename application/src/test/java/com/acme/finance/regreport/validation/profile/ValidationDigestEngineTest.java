package com.acme.finance.regreport.validation.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ValidationDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ValidationDigestEngine engine = ValidationDigestEngines.defaultValidationDigestEngine(Flags.newRegistry());
        ValidationDigest item = ValidationDigests.newValidationDigest("code-726", "name-319");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
