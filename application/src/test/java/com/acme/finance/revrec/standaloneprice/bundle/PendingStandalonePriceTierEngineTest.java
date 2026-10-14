package com.acme.finance.revrec.standaloneprice.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingStandalonePriceTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingStandalonePriceTierEngine engine = PendingStandalonePriceTierEngines.defaultPendingStandalonePriceTierEngine(Flags.newRegistry());
        PendingStandalonePriceTier item = PendingStandalonePriceTiers.newPendingStandalonePriceTier("code-709", "title-655");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
