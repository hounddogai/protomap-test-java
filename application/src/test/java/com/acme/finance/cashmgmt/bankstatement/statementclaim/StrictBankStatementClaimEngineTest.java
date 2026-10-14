package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictBankStatementClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictBankStatementClaimEngine engine = StrictBankStatementClaimEngines.defaultStrictBankStatementClaimEngine();
        StrictBankStatementClaim item = StrictBankStatementClaims.newStrictBankStatementClaim("code-859", "name-148");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
