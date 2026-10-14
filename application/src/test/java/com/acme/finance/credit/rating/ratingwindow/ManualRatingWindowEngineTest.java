package com.acme.finance.credit.rating.ratingwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualRatingWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualRatingWindowEngine engine = ManualRatingWindowEngines.defaultManualRatingWindowEngine();
        ManualRatingWindow item = ManualRatingWindows.newManualRatingWindow("code-477", "label-878");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
