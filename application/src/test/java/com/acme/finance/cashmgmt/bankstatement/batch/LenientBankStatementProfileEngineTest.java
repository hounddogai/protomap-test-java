package com.acme.finance.cashmgmt.bankstatement.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientBankStatementProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientBankStatementProfileEngine engine = LenientBankStatementProfileEngines.defaultLenientBankStatementProfileEngine(Flags.newRegistry());
        LenientBankStatementProfile item = LenientBankStatementProfiles.newLenientBankStatementProfile("code-990", "name-798");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
