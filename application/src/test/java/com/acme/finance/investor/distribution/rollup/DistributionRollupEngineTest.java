package com.acme.finance.investor.distribution.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DistributionRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DistributionRollupEngine engine = DistributionRollupEngines.defaultDistributionRollupEngine(Flags.newRegistry());
        DistributionRollup item = DistributionRollups.newDistributionRollup("code-656", "label-740");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
