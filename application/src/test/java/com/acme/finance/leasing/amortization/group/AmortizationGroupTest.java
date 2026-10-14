package com.acme.finance.leasing.amortization.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AmortizationGroupTest {
    @Test
    void startsInProposed() {
        AmortizationGroup item = AmortizationGroups.newAmortizationGroup("code-206", "title-917");
        assertEquals(AmortizationGroupStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        AmortizationGroup item = AmortizationGroups.newAmortizationGroup("code-206", "title-917");
        try {
            item.moveTo(AmortizationGroupStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AmortizationGroupStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AmortizationGroup item = AmortizationGroups.newAmortizationGroup("code-206", "title-917");
        item.setStatus(AmortizationGroupStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AmortizationGroupStatus.PROPOSED), "move");
    }
}
