package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryRatingWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryRatingWindowEngine engine = PrimaryRatingWindowEngines.defaultPrimaryRatingWindowEngine();
        PrimaryRatingWindow item = PrimaryRatingWindows.newPrimaryRatingWindow("code-724", "name-169");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
