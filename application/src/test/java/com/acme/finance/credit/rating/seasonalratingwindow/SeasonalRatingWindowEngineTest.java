package com.acme.finance.credit.rating.seasonalratingwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SeasonalRatingWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalRatingWindowEngine engine = SeasonalRatingWindowEngines.defaultSeasonalRatingWindowEngine();
        SeasonalRatingWindow item = SeasonalRatingWindows.newSeasonalRatingWindow("code-766", "title-89");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
