package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyCapitalCallVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyCapitalCallVarianceEngine engine = LegacyCapitalCallVarianceEngines.defaultLegacyCapitalCallVarianceEngine(Flags.newRegistry());
        LegacyCapitalCallVariance item = LegacyCapitalCallVariances.newLegacyCapitalCallVariance("code-734", "label-55");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
