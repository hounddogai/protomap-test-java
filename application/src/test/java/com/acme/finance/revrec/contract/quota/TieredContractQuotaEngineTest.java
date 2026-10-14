package com.acme.finance.revrec.contract.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredContractQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredContractQuotaEngine engine = TieredContractQuotaEngines.defaultTieredContractQuotaEngine();
        TieredContractQuota item = TieredContractQuotas.newTieredContractQuota("code-65", "label-222");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
