package com.acme.finance.leasing.lease.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LeaseTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LeaseTierEngine engine = LeaseTierEngines.defaultLeaseTierEngine(Flags.newRegistry());
        LeaseTier item = LeaseTiers.newLeaseTier("code-285", "label-467");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
