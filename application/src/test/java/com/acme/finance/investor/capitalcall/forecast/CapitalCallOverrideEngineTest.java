package com.acme.finance.investor.capitalcall.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CapitalCallOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CapitalCallOverrideEngine engine = CapitalCallOverrideEngines.defaultCapitalCallOverrideEngine(Flags.newRegistry());
        CapitalCallOverride item = CapitalCallOverrides.newCapitalCallOverride("code-837", "title-611");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
