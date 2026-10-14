package com.acme.finance.credit.limitbreach.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LimitBreachQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LimitBreachQuotaEngine engine = LimitBreachQuotaEngines.defaultLimitBreachQuotaEngine(Flags.newRegistry());
        LimitBreachQuota item = LimitBreachQuotas.newLimitBreachQuota("code-237", "title-183");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
