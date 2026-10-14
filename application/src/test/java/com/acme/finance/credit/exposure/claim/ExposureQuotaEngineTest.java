package com.acme.finance.credit.exposure.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ExposureQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ExposureQuotaEngine engine = ExposureQuotaEngines.defaultExposureQuotaEngine(Flags.newRegistry());
        ExposureQuota item = ExposureQuotas.newExposureQuota("code-424", "label-237");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
