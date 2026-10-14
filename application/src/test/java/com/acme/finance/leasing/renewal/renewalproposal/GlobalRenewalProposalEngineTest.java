package com.acme.finance.leasing.renewal.renewalproposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalRenewalProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalRenewalProposalEngine engine = GlobalRenewalProposalEngines.defaultGlobalRenewalProposalEngine(Flags.newRegistry());
        GlobalRenewalProposal item = GlobalRenewalProposals.newGlobalRenewalProposal("code-478", "name-602");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
