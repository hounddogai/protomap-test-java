package com.acme.finance.taxops.withholding.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WithholdingQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WithholdingQuotaEngine engine = WithholdingQuotaEngines.defaultWithholdingQuotaEngine(Flags.newRegistry());
        WithholdingQuota item = WithholdingQuotas.newWithholdingQuota("code-288", "name-217");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
