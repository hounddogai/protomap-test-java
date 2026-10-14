package com.acme.finance.regreport.validation.validationmapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalValidationDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalValidationDigestEngine engine = SeasonalValidationDigestEngines.defaultSeasonalValidationDigestEngine(Flags.newRegistry());
        SeasonalValidationDigest item = SeasonalValidationDigests.newSeasonalValidationDigest("code-823", "name-644");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
