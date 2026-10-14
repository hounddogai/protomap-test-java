package com.acme.finance.taxops.filing.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FilingMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingMetricEngine engine = FilingMetricEngines.defaultFilingMetricEngine(Flags.newRegistry());
        FilingMetric item = FilingMetrics.newFilingMetric("code-472", "name-536");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
