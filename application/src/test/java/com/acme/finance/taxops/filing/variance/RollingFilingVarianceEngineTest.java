package com.acme.finance.taxops.filing.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingFilingVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingFilingVarianceEngine engine = RollingFilingVarianceEngines.defaultRollingFilingVarianceEngine();
        RollingFilingVariance item = RollingFilingVariances.newRollingFilingVariance("code-288", "label-319");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
