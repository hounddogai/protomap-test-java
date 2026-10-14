package com.acme.finance.leasing.renewal.assignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RenewalRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RenewalRollupEngine engine = RenewalRollupEngines.defaultRenewalRollupEngine(Flags.newRegistry());
        RenewalRollup item = RenewalRollups.newRenewalRollup("code-428", "name-916");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
