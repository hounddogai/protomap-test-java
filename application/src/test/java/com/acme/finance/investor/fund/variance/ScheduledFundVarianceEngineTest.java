package com.acme.finance.investor.fund.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledFundVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledFundVarianceEngine engine = ScheduledFundVarianceEngines.defaultScheduledFundVarianceEngine(Flags.newRegistry());
        ScheduledFundVariance item = ScheduledFundVariances.newScheduledFundVariance("code-852", "title-642");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
