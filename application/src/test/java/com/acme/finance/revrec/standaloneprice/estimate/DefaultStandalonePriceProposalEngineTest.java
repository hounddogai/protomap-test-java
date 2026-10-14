package com.acme.finance.revrec.standaloneprice.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DefaultStandalonePriceProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultStandalonePriceProposalEngine engine = DefaultStandalonePriceProposalEngines.defaultDefaultStandalonePriceProposalEngine(Flags.newRegistry());
        DefaultStandalonePriceProposal item = DefaultStandalonePriceProposals.newDefaultStandalonePriceProposal("code-761", "label-16");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
