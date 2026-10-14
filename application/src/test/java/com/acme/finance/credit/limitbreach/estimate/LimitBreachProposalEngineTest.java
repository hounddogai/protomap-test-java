package com.acme.finance.credit.limitbreach.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LimitBreachProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LimitBreachProposalEngine engine = LimitBreachProposalEngines.defaultLimitBreachProposalEngine(Flags.newRegistry());
        LimitBreachProposal item = LimitBreachProposals.newLimitBreachProposal("code-995", "name-652");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
