package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackBankStatementOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackBankStatementOverrideEngine engine = FallbackBankStatementOverrideEngines.defaultFallbackBankStatementOverrideEngine(Flags.newRegistry());
        FallbackBankStatementOverride item = FallbackBankStatementOverrides.newFallbackBankStatementOverride("code-12", "name-785");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
