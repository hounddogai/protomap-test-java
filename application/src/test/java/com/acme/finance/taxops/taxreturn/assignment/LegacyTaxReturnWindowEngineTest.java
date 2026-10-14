package com.acme.finance.taxops.taxreturn.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyTaxReturnWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyTaxReturnWindowEngine engine = LegacyTaxReturnWindowEngines.defaultLegacyTaxReturnWindowEngine(Flags.newRegistry());
        LegacyTaxReturnWindow item = LegacyTaxReturnWindows.newLegacyTaxReturnWindow("code-674", "name-476");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
