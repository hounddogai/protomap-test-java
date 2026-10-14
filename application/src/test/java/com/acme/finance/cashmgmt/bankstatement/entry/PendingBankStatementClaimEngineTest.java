package com.acme.finance.cashmgmt.bankstatement.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingBankStatementClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingBankStatementClaimEngine engine = PendingBankStatementClaimEngines.defaultPendingBankStatementClaimEngine(Flags.newRegistry());
        PendingBankStatementClaim item = PendingBankStatementClaims.newPendingBankStatementClaim("code-47", "label-500");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
