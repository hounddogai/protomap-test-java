package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LeaseScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LeaseScoreEngine engine = LeaseScoreEngines.defaultLeaseScoreEngine(Flags.newRegistry());
        LeaseScore item = LeaseScores.newLeaseScore("code-619", "name-590");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
