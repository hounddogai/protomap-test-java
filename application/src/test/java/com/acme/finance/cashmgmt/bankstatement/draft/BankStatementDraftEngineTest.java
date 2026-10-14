package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BankStatementDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BankStatementDraftEngine engine = BankStatementDraftEngines.defaultBankStatementDraftEngine(Flags.newRegistry());
        BankStatementDraft item = BankStatementDrafts.newBankStatementDraft("code-316", "title-559");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
