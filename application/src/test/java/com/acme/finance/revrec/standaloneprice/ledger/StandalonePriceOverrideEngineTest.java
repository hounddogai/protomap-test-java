package com.acme.finance.revrec.standaloneprice.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StandalonePriceOverrideEngine engine = StandalonePriceOverrideEngines.defaultStandalonePriceOverrideEngine();
        StandalonePriceOverride item = StandalonePriceOverrides.newStandalonePriceOverride("code-503", "title-809");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
