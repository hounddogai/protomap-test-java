package com.acme.finance.closeops.consolidation.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WeightedConsolidationEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WeightedConsolidationEstimateEngine engine = WeightedConsolidationEstimateEngines.defaultWeightedConsolidationEstimateEngine(Flags.newRegistry());
        WeightedConsolidationEstimate item = WeightedConsolidationEstimates.newWeightedConsolidationEstimate("code-284", "label-548");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
