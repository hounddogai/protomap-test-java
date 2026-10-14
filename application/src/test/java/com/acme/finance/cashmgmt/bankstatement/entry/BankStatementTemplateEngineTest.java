package com.acme.finance.cashmgmt.bankstatement.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BankStatementTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BankStatementTemplateEngine engine = BankStatementTemplateEngines.defaultBankStatementTemplateEngine(Flags.newRegistry());
        BankStatementTemplate item = BankStatementTemplates.newBankStatementTemplate("code-776", "name-561");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
