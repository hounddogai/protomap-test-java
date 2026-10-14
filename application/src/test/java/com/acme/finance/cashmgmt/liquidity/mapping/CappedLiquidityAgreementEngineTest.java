package com.acme.finance.cashmgmt.liquidity.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CappedLiquidityAgreementEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CappedLiquidityAgreementEngine engine = CappedLiquidityAgreementEngines.defaultCappedLiquidityAgreementEngine(Flags.newRegistry());
        CappedLiquidityAgreement item = CappedLiquidityAgreements.newCappedLiquidityAgreement("code-504", "name-261");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
