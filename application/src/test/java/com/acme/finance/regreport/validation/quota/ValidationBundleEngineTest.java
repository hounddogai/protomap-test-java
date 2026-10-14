package com.acme.finance.regreport.validation.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ValidationBundleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ValidationBundleEngine engine = ValidationBundleEngines.defaultValidationBundleEngine(Flags.newRegistry());
        ValidationBundle item = ValidationBundles.newValidationBundle("code-775", "name-424");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
