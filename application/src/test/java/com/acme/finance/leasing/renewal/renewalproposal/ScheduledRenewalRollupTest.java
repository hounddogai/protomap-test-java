package com.acme.finance.leasing.renewal.renewalproposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledRenewalRollupTest {
    @Test
    void startsInProposed() {
        ScheduledRenewalRollup item = ScheduledRenewalRollups.newScheduledRenewalRollup("code-473", "label-318");
        assertEquals(ScheduledRenewalRollupStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ScheduledRenewalRollup item = ScheduledRenewalRollups.newScheduledRenewalRollup("code-473", "label-318");
        try {
            item.moveTo(ScheduledRenewalRollupStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScheduledRenewalRollupStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ScheduledRenewalRollup item = ScheduledRenewalRollups.newScheduledRenewalRollup("code-473", "label-318");
        item.setStatus(ScheduledRenewalRollupStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScheduledRenewalRollupStatus.PROPOSED), "move");
    }
}
