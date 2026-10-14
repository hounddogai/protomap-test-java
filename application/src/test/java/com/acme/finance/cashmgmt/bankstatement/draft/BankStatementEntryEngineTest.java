package com.acme.finance.cashmgmt.bankstatement.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BankStatementEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BankStatementEntryEngine engine = BankStatementEntryEngines.defaultBankStatementEntryEngine(Flags.newRegistry());
        BankStatementEntry item = BankStatementEntries.newBankStatementEntry("code-685", "title-267");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
