package com.acme.finance.leasing.renewal.renewalproposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledRenewalRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledRenewalRollupEngine engine = ScheduledRenewalRollupEngines.defaultScheduledRenewalRollupEngine(Flags.newRegistry());
        ScheduledRenewalRollup item = ScheduledRenewalRollups.newScheduledRenewalRollup("code-473", "label-318");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
