package com.acme.finance.cashmgmt.bankstatement.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BankStatementRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BankStatementRuleEngine engine = BankStatementRuleEngines.defaultBankStatementRuleEngine(Flags.newRegistry());
        BankStatementRule item = BankStatementRules.newBankStatementRule("code-241", "label-237");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
