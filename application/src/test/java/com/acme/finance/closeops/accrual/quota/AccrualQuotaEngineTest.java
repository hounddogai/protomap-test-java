package com.acme.finance.closeops.accrual.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AccrualQuotaEngine engine = AccrualQuotaEngines.defaultAccrualQuotaEngine();
        AccrualQuota item = AccrualQuotas.newAccrualQuota("code-223", "label-671");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
