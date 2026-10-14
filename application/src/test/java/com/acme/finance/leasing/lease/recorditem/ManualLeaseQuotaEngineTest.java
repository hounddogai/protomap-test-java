package com.acme.finance.leasing.lease.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualLeaseQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualLeaseQuotaEngine engine = ManualLeaseQuotaEngines.defaultManualLeaseQuotaEngine();
        ManualLeaseQuota item = ManualLeaseQuotas.newManualLeaseQuota("code-190", "title-452");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
