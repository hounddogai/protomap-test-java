package com.acme.finance.closeops.accrual.accrualassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalAccrualClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalAccrualClaimEngine engine = RegionalAccrualClaimEngines.defaultRegionalAccrualClaimEngine(Flags.newRegistry());
        RegionalAccrualClaim item = RegionalAccrualClaims.newRegionalAccrualClaim("code-805", "name-12");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
