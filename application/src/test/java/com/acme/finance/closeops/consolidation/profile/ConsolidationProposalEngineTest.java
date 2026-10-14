package com.acme.finance.closeops.consolidation.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ConsolidationProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ConsolidationProposalEngine engine = ConsolidationProposalEngines.defaultConsolidationProposalEngine(Flags.newRegistry());
        ConsolidationProposal item = ConsolidationProposals.newConsolidationProposal("code-266", "label-678");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
