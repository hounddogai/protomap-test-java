package com.acme.finance.cashmgmt.cashposition.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CashPositionDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CashPositionDigestEngine engine = CashPositionDigestEngines.defaultCashPositionDigestEngine(Flags.newRegistry());
        CashPositionDigest item = CashPositionDigests.newCashPositionDigest("code-816", "title-841");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
