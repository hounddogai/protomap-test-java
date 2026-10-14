package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AmortizationTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AmortizationTierEngine engine = AmortizationTierEngines.defaultAmortizationTierEngine(Flags.newRegistry());
        AmortizationTier item = AmortizationTiers.newAmortizationTier("code-873", "label-881");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
