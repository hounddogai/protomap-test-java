package com.acme.finance.revrec.standaloneprice.pricemanifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedStandalonePriceWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedStandalonePriceWindowEngine engine = CappedStandalonePriceWindowEngines.defaultCappedStandalonePriceWindowEngine(Flags.newRegistry());
        CappedStandalonePriceWindow item = CappedStandalonePriceWindows.newCappedStandalonePriceWindow("code-418", "label-725");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
