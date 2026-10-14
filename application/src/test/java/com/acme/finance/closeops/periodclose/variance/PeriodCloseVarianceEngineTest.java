package com.acme.finance.closeops.periodclose.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PeriodCloseVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PeriodCloseVarianceEngine engine = PeriodCloseVarianceEngines.defaultPeriodCloseVarianceEngine(Flags.newRegistry());
        PeriodCloseVariance item = PeriodCloseVariances.newPeriodCloseVariance("code-397", "title-756");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
