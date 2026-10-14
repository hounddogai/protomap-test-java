package com.acme.finance.fpna.driver.driveroverride;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DriverProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DriverProposalEngine engine = DriverProposalEngines.defaultDriverProposalEngine(Flags.newRegistry());
        DriverProposal item = DriverProposals.newDriverProposal("code-108", "label-931");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
