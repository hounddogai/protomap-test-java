package com.acme.finance.cashmgmt.bankstatement.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BankStatementPolicyEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BankStatementPolicyEngine engine = BankStatementPolicyEngines.defaultBankStatementPolicyEngine(Flags.newRegistry());
        BankStatementPolicy item = BankStatementPolicies.newBankStatementPolicy("code-828", "name-621");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
