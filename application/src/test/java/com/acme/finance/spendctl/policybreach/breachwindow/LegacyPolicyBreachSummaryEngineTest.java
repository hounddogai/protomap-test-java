package com.acme.finance.spendctl.policybreach.breachwindow;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyPolicyBreachSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyPolicyBreachSummaryEngine engine = LegacyPolicyBreachSummaryEngines.defaultLegacyPolicyBreachSummaryEngine(Flags.newRegistry());
        LegacyPolicyBreachSummary item = LegacyPolicyBreachSummaries.newLegacyPolicyBreachSummary("code-995", "label-279");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
