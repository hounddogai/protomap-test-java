package com.acme.finance.revrec.standaloneprice.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StandalonePricePolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StandalonePricePolicyEngine engine = StandalonePricePolicyEngines.defaultStandalonePricePolicyEngine(Flags.newRegistry());
        StandalonePricePolicy item = StandalonePricePolicies.newStandalonePricePolicy("code-244", "name-643");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
