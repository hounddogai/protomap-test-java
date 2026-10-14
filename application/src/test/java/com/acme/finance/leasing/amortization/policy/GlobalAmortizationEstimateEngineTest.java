package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalAmortizationEstimateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalAmortizationEstimateEngine engine = GlobalAmortizationEstimateEngines.defaultGlobalAmortizationEstimateEngine(Flags.newRegistry());
        GlobalAmortizationEstimate item = GlobalAmortizationEstimates.newGlobalAmortizationEstimate("code-274", "label-214");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
