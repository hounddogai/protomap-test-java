package com.acme.finance.spendctl.spendlimit.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StrictSpendLimitProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StrictSpendLimitProposalEngine engine = StrictSpendLimitProposalEngines.defaultStrictSpendLimitProposalEngine(Flags.newRegistry());
        StrictSpendLimitProposal item = StrictSpendLimitProposals.newStrictSpendLimitProposal("code-265", "title-889");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
