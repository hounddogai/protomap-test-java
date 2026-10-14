package com.acme.finance.taxops.filing.filingclaim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingFilingClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingFilingClaimEngine engine = RollingFilingClaimEngines.defaultRollingFilingClaimEngine(Flags.newRegistry());
        RollingFilingClaim item = RollingFilingClaims.newRollingFilingClaim("code-865", "label-1");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
