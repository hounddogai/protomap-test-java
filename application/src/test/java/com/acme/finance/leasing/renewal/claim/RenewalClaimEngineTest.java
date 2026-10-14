package com.acme.finance.leasing.renewal.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RenewalClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RenewalClaimEngine engine = RenewalClaimEngines.defaultRenewalClaimEngine(Flags.newRegistry());
        RenewalClaim item = RenewalClaims.newRenewalClaim("code-73", "label-643");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
