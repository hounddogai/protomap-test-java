package com.acme.finance.cashmgmt.cashposition.positionquota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackCashPositionQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackCashPositionQuotaEngine engine = FallbackCashPositionQuotaEngines.defaultFallbackCashPositionQuotaEngine(Flags.newRegistry());
        FallbackCashPositionQuota item = FallbackCashPositionQuotas.newFallbackCashPositionQuota("code-333", "label-532");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
