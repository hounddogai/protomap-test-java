package com.acme.finance.investor.distribution.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingDistributionRuleTest {
    @Test
    void startsInProposed() {
        PendingDistributionRule item = PendingDistributionRules.newPendingDistributionRule("code-677", "label-832");
        assertEquals(PendingDistributionRuleStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        PendingDistributionRule item = PendingDistributionRules.newPendingDistributionRule("code-677", "label-832");
        try {
            item.moveTo(PendingDistributionRuleStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingDistributionRuleStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        PendingDistributionRule item = PendingDistributionRules.newPendingDistributionRule("code-677", "label-832");
        item.setStatus(PendingDistributionRuleStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingDistributionRuleStatus.PROPOSED), "move");
    }
}
