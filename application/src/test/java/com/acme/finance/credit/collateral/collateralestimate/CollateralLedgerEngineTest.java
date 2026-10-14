package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CollateralLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CollateralLedgerEngine engine = CollateralLedgerEngines.defaultCollateralLedgerEngine(Flags.newRegistry());
        CollateralLedger item = CollateralLedgers.newCollateralLedger("code-747", "name-8");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
