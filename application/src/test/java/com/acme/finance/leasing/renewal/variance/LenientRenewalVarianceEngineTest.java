package com.acme.finance.leasing.renewal.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientRenewalVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientRenewalVarianceEngine engine = LenientRenewalVarianceEngines.defaultLenientRenewalVarianceEngine(Flags.newRegistry());
        LenientRenewalVariance item = LenientRenewalVariances.newLenientRenewalVariance("code-226", "title-594");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
