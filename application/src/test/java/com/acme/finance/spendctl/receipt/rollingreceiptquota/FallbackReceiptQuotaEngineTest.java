package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackReceiptQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackReceiptQuotaEngine engine = FallbackReceiptQuotaEngines.defaultFallbackReceiptQuotaEngine(Flags.newRegistry());
        FallbackReceiptQuota item = FallbackReceiptQuotas.newFallbackReceiptQuota("code-81", "name-19");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
