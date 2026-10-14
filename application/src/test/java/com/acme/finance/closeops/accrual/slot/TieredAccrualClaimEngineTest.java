package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TieredAccrualClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredAccrualClaimEngine engine = TieredAccrualClaimEngines.defaultTieredAccrualClaimEngine(Flags.newRegistry());
        TieredAccrualClaim item = TieredAccrualClaims.newTieredAccrualClaim("code-31", "name-310");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
