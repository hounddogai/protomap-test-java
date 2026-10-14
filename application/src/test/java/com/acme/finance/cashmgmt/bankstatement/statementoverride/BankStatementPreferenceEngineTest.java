package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BankStatementPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BankStatementPreferenceEngine engine = BankStatementPreferenceEngines.defaultBankStatementPreferenceEngine(Flags.newRegistry());
        BankStatementPreference item = BankStatementPreferences.newBankStatementPreference("code-659", "label-826");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
