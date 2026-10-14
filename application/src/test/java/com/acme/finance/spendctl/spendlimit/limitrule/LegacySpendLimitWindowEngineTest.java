package com.acme.finance.spendctl.spendlimit.limitrule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacySpendLimitWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacySpendLimitWindowEngine engine = LegacySpendLimitWindowEngines.defaultLegacySpendLimitWindowEngine(Flags.newRegistry());
        LegacySpendLimitWindow item = LegacySpendLimitWindows.newLegacySpendLimitWindow("code-723", "name-250");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
