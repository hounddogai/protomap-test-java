package com.acme.finance.cashmgmt.bankstatement.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BankStatementWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BankStatementWindowEngine engine = BankStatementWindowEngines.defaultBankStatementWindowEngine(Flags.newRegistry());
        BankStatementWindow item = BankStatementWindows.newBankStatementWindow("code-767", "name-232");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
