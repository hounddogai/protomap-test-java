package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledFilingRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledFilingRuleEngine engine = ScheduledFilingRuleEngines.defaultScheduledFilingRuleEngine(Flags.newRegistry());
        ScheduledFilingRule item = ScheduledFilingRules.newScheduledFilingRule("code-130", "title-493");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
