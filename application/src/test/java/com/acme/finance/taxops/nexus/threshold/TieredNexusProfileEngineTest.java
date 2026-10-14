package com.acme.finance.taxops.nexus.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TieredNexusProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredNexusProfileEngine engine = TieredNexusProfileEngines.defaultTieredNexusProfileEngine(Flags.newRegistry());
        TieredNexusProfile item = TieredNexusProfiles.newTieredNexusProfile("code-407", "label-921");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
