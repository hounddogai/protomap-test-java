package com.acme.finance.revrec.billing.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BillingQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BillingQuotaEngine engine = BillingQuotaEngines.defaultBillingQuotaEngine(Flags.newRegistry());
        BillingQuota item = BillingQuotas.newBillingQuota("code-379", "title-198");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
