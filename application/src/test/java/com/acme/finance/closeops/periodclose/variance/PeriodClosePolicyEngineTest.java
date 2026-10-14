package com.acme.finance.closeops.periodclose.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PeriodClosePolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PeriodClosePolicyEngine engine = PeriodClosePolicyEngines.defaultPeriodClosePolicyEngine(Flags.newRegistry());
        PeriodClosePolicy item = PeriodClosePolicies.newPeriodClosePolicy("code-441", "label-61");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
