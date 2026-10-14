package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BankStatementAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BankStatementAgreementEngine engine = BankStatementAgreementEngines.defaultBankStatementAgreementEngine(Flags.newRegistry());
        BankStatementAgreement item = BankStatementAgreements.newBankStatementAgreement("code-105", "name-151");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
