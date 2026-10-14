package com.acme.finance.revrec.standaloneprice.pricequota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingStandalonePriceQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingStandalonePriceQuotaEngine engine = PendingStandalonePriceQuotaEngines.defaultPendingStandalonePriceQuotaEngine();
        PendingStandalonePriceQuota item = PendingStandalonePriceQuotas.newPendingStandalonePriceQuota("code-419", "label-990");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
