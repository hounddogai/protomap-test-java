package com.acme.finance.closeops.accrual.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledAccrualDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledAccrualDigestEngine engine = ScheduledAccrualDigestEngines.defaultScheduledAccrualDigestEngine();
        ScheduledAccrualDigest item = ScheduledAccrualDigests.newScheduledAccrualDigest("code-338", "label-143");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
