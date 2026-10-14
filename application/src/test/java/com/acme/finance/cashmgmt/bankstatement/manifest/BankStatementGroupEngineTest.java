package com.acme.finance.cashmgmt.bankstatement.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class BankStatementGroupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        BankStatementGroupEngine engine = BankStatementGroupEngines.defaultBankStatementGroupEngine(Flags.newRegistry());
        BankStatementGroup item = BankStatementGroups.newBankStatementGroup("code-607", "label-991");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
