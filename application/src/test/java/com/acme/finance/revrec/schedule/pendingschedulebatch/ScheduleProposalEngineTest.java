package com.acme.finance.revrec.schedule.pendingschedulebatch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduleProposalEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduleProposalEngine engine = ScheduleProposalEngines.defaultScheduleProposalEngine(Flags.newRegistry());
        ScheduleProposal item = ScheduleProposals.newScheduleProposal("code-91", "label-25");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
