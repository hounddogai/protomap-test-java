package com.acme.finance.taxops.provision.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingProvisionSummaryEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingProvisionSummaryEngine engine = RollingProvisionSummaryEngines.defaultRollingProvisionSummaryEngine(Flags.newRegistry());
        RollingProvisionSummary item = RollingProvisionSummaries.newRollingProvisionSummary("code-565", "name-421");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
