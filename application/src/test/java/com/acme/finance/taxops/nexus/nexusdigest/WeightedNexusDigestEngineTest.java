package com.acme.finance.taxops.nexus.nexusdigest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedNexusDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedNexusDigestEngine engine = WeightedNexusDigestEngines.defaultWeightedNexusDigestEngine(Flags.newRegistry());
        WeightedNexusDigest item = WeightedNexusDigests.newWeightedNexusDigest("code-337", "name-182");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
