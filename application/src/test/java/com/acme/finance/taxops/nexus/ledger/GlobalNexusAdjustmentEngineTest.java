package com.acme.finance.taxops.nexus.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalNexusAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalNexusAdjustmentEngine engine = GlobalNexusAdjustmentEngines.defaultGlobalNexusAdjustmentEngine(Flags.newRegistry());
        GlobalNexusAdjustment item = GlobalNexusAdjustments.newGlobalNexusAdjustment("code-332", "name-669");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
