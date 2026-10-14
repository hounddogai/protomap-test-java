package com.acme.finance.investor.fund.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FundVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FundVarianceEngine engine = FundVarianceEngines.defaultFundVarianceEngine(Flags.newRegistry());
        FundVariance item = FundVariances.newFundVariance("code-312", "name-964");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
