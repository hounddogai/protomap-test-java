package com.acme.finance.investor.fund.fundmetric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedFundTargetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedFundTargetEngine engine = CappedFundTargetEngines.defaultCappedFundTargetEngine(Flags.newRegistry());
        CappedFundTarget item = CappedFundTargets.newCappedFundTarget("code-654", "title-628");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
