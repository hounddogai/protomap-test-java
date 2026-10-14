package com.acme.finance.leasing.amortization.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryAmortizationCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryAmortizationCycleEngine engine = PrimaryAmortizationCycleEngines.defaultPrimaryAmortizationCycleEngine(Flags.newRegistry());
        PrimaryAmortizationCycle item = PrimaryAmortizationCycles.newPrimaryAmortizationCycle("code-435", "title-432");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
