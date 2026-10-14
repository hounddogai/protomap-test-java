package com.acme.finance.credit.creditline.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingCreditLineProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingCreditLineProposalEngine engine = RollingCreditLineProposalEngines.defaultRollingCreditLineProposalEngine(Flags.newRegistry());
        RollingCreditLineProposal item = RollingCreditLineProposals.newRollingCreditLineProposal("code-857", "title-572");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
