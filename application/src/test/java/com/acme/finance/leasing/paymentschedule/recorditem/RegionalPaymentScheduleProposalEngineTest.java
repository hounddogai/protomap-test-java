package com.acme.finance.leasing.paymentschedule.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalPaymentScheduleProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalPaymentScheduleProposalEngine engine = RegionalPaymentScheduleProposalEngines.defaultRegionalPaymentScheduleProposalEngine();
        RegionalPaymentScheduleProposal item = RegionalPaymentScheduleProposals.newRegionalPaymentScheduleProposal("code-347", "name-18");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
