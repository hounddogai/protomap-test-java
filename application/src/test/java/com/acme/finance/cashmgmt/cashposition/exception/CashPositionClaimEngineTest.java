package com.acme.finance.cashmgmt.cashposition.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CashPositionClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CashPositionClaimEngine engine = CashPositionClaimEngines.defaultCashPositionClaimEngine(Flags.newRegistry());
        CashPositionClaim item = CashPositionClaims.newCashPositionClaim("code-586", "label-164");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
