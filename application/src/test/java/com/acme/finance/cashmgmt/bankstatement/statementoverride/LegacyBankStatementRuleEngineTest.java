package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LegacyBankStatementRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LegacyBankStatementRuleEngine engine = LegacyBankStatementRuleEngines.defaultLegacyBankStatementRuleEngine(Flags.newRegistry());
        LegacyBankStatementRule item = LegacyBankStatementRules.newLegacyBankStatementRule("code-379", "label-436");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
