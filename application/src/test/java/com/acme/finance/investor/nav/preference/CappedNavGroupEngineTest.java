package com.acme.finance.investor.nav.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedNavGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedNavGroupEngine engine = CappedNavGroupEngines.defaultCappedNavGroupEngine(Flags.newRegistry());
        CappedNavGroup item = CappedNavGroups.newCappedNavGroup("code-230", "name-413");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
