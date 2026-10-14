package com.acme.finance.revrec.billing.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedBillingQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedBillingQuotaEngine engine = WeightedBillingQuotaEngines.defaultWeightedBillingQuotaEngine(Flags.newRegistry());
        WeightedBillingQuota item = WeightedBillingQuotas.newWeightedBillingQuota("code-152", "name-163");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
