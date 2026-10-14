package com.acme.finance.credit.creditline.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingCreditLineMilestoneEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingCreditLineMilestoneEngine engine = PendingCreditLineMilestoneEngines.defaultPendingCreditLineMilestoneEngine(Flags.newRegistry());
        PendingCreditLineMilestone item = PendingCreditLineMilestones.newPendingCreditLineMilestone("code-2", "title-332");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
