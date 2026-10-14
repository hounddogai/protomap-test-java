package com.acme.finance.cashmgmt.liquidity.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalLiquidityLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalLiquidityLedgerEngine engine = GlobalLiquidityLedgerEngines.defaultGlobalLiquidityLedgerEngine(Flags.newRegistry());
        GlobalLiquidityLedger item = GlobalLiquidityLedgers.newGlobalLiquidityLedger("code-629", "label-461");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
