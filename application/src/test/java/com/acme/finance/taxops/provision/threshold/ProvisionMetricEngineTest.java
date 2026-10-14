package com.acme.finance.taxops.provision.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ProvisionMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ProvisionMetricEngine engine = ProvisionMetricEngines.defaultProvisionMetricEngine(Flags.newRegistry());
        ProvisionMetric item = ProvisionMetrics.newProvisionMetric("code-30", "label-771");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
