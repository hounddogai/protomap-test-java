package com.acme.finance.taxops.withholding.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class WithholdingProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        WithholdingProposalEngine engine = WithholdingProposalEngines.defaultWithholdingProposalEngine(Flags.newRegistry());
        WithholdingProposal item = WithholdingProposals.newWithholdingProposal("code-238", "title-685");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
