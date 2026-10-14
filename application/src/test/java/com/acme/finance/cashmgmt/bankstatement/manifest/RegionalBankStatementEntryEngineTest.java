package com.acme.finance.cashmgmt.bankstatement.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalBankStatementEntryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalBankStatementEntryEngine engine = RegionalBankStatementEntryEngines.defaultRegionalBankStatementEntryEngine(Flags.newRegistry());
        RegionalBankStatementEntry item = RegionalBankStatementEntries.newRegionalBankStatementEntry("code-469", "name-787");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
