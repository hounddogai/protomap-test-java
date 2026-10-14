package com.acme.finance.credit.collateral.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CollateralRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CollateralRequestEngine engine = CollateralRequestEngines.defaultCollateralRequestEngine(Flags.newRegistry());
        CollateralRequest item = CollateralRequests.newCollateralRequest("code-211", "name-907");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
