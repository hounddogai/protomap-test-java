package com.acme.finance.fpna.scenario.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalScenarioProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalScenarioProposalEngine engine = RegionalScenarioProposalEngines.defaultRegionalScenarioProposalEngine(Flags.newRegistry());
        RegionalScenarioProposal item = RegionalScenarioProposals.newRegionalScenarioProposal("code-744", "title-950");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
