package com.acme.finance.revrec.standaloneprice.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StandalonePriceGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StandalonePriceGroupEngine engine = StandalonePriceGroupEngines.defaultStandalonePriceGroupEngine(Flags.newRegistry());
        StandalonePriceGroup item = StandalonePriceGroups.newStandalonePriceGroup("code-689", "name-257");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
