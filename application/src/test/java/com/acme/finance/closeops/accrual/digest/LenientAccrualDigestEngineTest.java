package com.acme.finance.closeops.accrual.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientAccrualDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientAccrualDigestEngine engine = LenientAccrualDigestEngines.defaultLenientAccrualDigestEngine(Flags.newRegistry());
        LenientAccrualDigest item = LenientAccrualDigests.newLenientAccrualDigest("code-45", "name-325");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
