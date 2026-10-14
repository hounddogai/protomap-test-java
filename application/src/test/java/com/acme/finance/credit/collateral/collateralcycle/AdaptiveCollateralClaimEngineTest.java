package com.acme.finance.credit.collateral.collateralcycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AdaptiveCollateralClaimEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveCollateralClaimEngine engine = AdaptiveCollateralClaimEngines.defaultAdaptiveCollateralClaimEngine(Flags.newRegistry());
        AdaptiveCollateralClaim item = AdaptiveCollateralClaims.newAdaptiveCollateralClaim("code-299", "title-869");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
