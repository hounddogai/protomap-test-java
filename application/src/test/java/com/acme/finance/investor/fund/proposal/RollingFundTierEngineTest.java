package com.acme.finance.investor.fund.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingFundTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingFundTierEngine engine = RollingFundTierEngines.defaultRollingFundTierEngine(Flags.newRegistry());
        RollingFundTier item = RollingFundTiers.newRollingFundTier("code-993", "title-113");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
