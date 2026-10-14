package com.acme.finance.investor.capitalcall.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CapitalCallMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CapitalCallMilestoneEngine engine = CapitalCallMilestoneEngines.defaultCapitalCallMilestoneEngine(Flags.newRegistry());
        CapitalCallMilestone item = CapitalCallMilestones.newCapitalCallMilestone("code-93", "label-143");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
