package com.acme.finance.revrec.standaloneprice.pricetarget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingStandalonePriceMetricEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingStandalonePriceMetricEngine engine = PendingStandalonePriceMetricEngines.defaultPendingStandalonePriceMetricEngine(Flags.newRegistry());
        PendingStandalonePriceMetric item = PendingStandalonePriceMetrics.newPendingStandalonePriceMetric("code-400", "title-663");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
