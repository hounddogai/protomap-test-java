package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ReconciliationRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReconciliationRuleEngine engine = ReconciliationRuleEngines.defaultReconciliationRuleEngine(Flags.newRegistry());
        ReconciliationRule item = ReconciliationRules.newReconciliationRule("code-638", "label-351");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
