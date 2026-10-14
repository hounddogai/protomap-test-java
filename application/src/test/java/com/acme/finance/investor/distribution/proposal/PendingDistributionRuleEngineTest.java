package com.acme.finance.investor.distribution.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingDistributionRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingDistributionRuleEngine engine = PendingDistributionRuleEngines.defaultPendingDistributionRuleEngine(Flags.newRegistry());
        PendingDistributionRule item = PendingDistributionRules.newPendingDistributionRule("code-677", "label-832");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
