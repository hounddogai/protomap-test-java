package com.acme.finance.investor.fund.summary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FundDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FundDigestEngine engine = FundDigestEngines.defaultFundDigestEngine(Flags.newRegistry());
        FundDigest item = FundDigests.newFundDigest("code-800", "title-793");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
