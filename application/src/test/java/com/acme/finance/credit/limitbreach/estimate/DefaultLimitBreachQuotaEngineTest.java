package com.acme.finance.credit.limitbreach.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DefaultLimitBreachQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultLimitBreachQuotaEngine engine = DefaultLimitBreachQuotaEngines.defaultDefaultLimitBreachQuotaEngine(Flags.newRegistry());
        DefaultLimitBreachQuota item = DefaultLimitBreachQuotas.newDefaultLimitBreachQuota("code-536", "title-708");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
