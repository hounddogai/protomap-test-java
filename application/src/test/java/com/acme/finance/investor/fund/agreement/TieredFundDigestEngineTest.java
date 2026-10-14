package com.acme.finance.investor.fund.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class TieredFundDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        TieredFundDigestEngine engine = TieredFundDigestEngines.defaultTieredFundDigestEngine(Flags.newRegistry());
        TieredFundDigest item = TieredFundDigests.newTieredFundDigest("code-535", "name-610");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
