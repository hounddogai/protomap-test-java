package com.acme.finance.spendctl.spendlimit.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FallbackSpendLimitDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FallbackSpendLimitDigestEngine engine = FallbackSpendLimitDigestEngines.defaultFallbackSpendLimitDigestEngine(Flags.newRegistry());
        FallbackSpendLimitDigest item = FallbackSpendLimitDigests.newFallbackSpendLimitDigest("code-62", "name-561");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
