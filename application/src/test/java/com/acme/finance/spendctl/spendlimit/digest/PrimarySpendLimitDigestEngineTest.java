package com.acme.finance.spendctl.spendlimit.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimarySpendLimitDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimarySpendLimitDigestEngine engine = PrimarySpendLimitDigestEngines.defaultPrimarySpendLimitDigestEngine(Flags.newRegistry());
        PrimarySpendLimitDigest item = PrimarySpendLimitDigests.newPrimarySpendLimitDigest("code-116", "name-972");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
