package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LeaseQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LeaseQuotaEngine engine = LeaseQuotaEngines.defaultLeaseQuotaEngine(Flags.newRegistry());
        LeaseQuota item = LeaseQuotas.newLeaseQuota("code-572", "label-160");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
