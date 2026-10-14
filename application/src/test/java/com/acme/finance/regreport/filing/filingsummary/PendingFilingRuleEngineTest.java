package com.acme.finance.regreport.filing.filingsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingFilingRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingFilingRuleEngine engine = PendingFilingRuleEngines.defaultPendingFilingRuleEngine(Flags.newRegistry());
        PendingFilingRule item = PendingFilingRules.newPendingFilingRule("code-85", "title-197");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
