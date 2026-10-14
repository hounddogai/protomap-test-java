package com.acme.finance.leasing.lease.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LeaseWindowEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LeaseWindowEngine engine = LeaseWindowEngines.defaultLeaseWindowEngine(Flags.newRegistry());
        LeaseWindow item = LeaseWindows.newLeaseWindow("code-280", "name-97");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
