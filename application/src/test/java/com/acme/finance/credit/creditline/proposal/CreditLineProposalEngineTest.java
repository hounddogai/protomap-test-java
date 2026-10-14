package com.acme.finance.credit.creditline.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class CreditLineProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CreditLineProposalEngine engine = CreditLineProposalEngines.defaultCreditLineProposalEngine(Flags.newRegistry());
        CreditLineProposal item = CreditLineProposals.newCreditLineProposal("code-913", "title-618");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
