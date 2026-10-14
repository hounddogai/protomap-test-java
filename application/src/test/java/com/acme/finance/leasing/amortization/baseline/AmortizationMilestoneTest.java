package com.acme.finance.leasing.amortization.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationMilestoneTest {
    @Test
    void startsInProposed() {
        AmortizationMilestone item = AmortizationMilestones.newAmortizationMilestone("code-198", "label-574");
        assertEquals(AmortizationMilestoneStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        AmortizationMilestone item = AmortizationMilestones.newAmortizationMilestone("code-198", "label-574");
        try {
            item.moveTo(AmortizationMilestoneStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AmortizationMilestoneStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AmortizationMilestone item = AmortizationMilestones.newAmortizationMilestone("code-198", "label-574");
        item.setStatus(AmortizationMilestoneStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AmortizationMilestoneStatus.PROPOSED), "move");
    }
}
