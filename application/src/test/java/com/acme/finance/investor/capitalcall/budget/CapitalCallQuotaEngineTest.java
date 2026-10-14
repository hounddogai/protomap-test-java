package com.acme.finance.investor.capitalcall.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CapitalCallQuotaEngine engine = CapitalCallQuotaEngines.defaultCapitalCallQuotaEngine();
        CapitalCallQuota item = CapitalCallQuotas.newCapitalCallQuota("code-297", "label-117");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
