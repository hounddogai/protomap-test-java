package com.acme.finance.taxops.provision.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedProvisionWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedProvisionWindowEngine engine = CappedProvisionWindowEngines.defaultCappedProvisionWindowEngine(Flags.newRegistry());
        CappedProvisionWindow item = CappedProvisionWindows.newCappedProvisionWindow("code-349", "title-132");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
