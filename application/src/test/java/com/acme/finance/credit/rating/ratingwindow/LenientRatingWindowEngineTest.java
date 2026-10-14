package com.acme.finance.credit.rating.ratingwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientRatingWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientRatingWindowEngine engine = LenientRatingWindowEngines.defaultLenientRatingWindowEngine(Flags.newRegistry());
        LenientRatingWindow item = LenientRatingWindows.newLenientRatingWindow("code-689", "label-323");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
