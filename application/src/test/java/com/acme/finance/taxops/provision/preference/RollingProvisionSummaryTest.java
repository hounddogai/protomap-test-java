package com.acme.finance.taxops.provision.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingProvisionSummaryTest {
    @Test
    void startsInRequested() {
        RollingProvisionSummary item = RollingProvisionSummaries.newRollingProvisionSummary("code-565", "name-421");
        assertEquals(RollingProvisionSummaryStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        RollingProvisionSummary item = RollingProvisionSummaries.newRollingProvisionSummary("code-565", "name-421");
        try {
            item.moveTo(RollingProvisionSummaryStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingProvisionSummaryStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RollingProvisionSummary item = RollingProvisionSummaries.newRollingProvisionSummary("code-565", "name-421");
        item.setStatus(RollingProvisionSummaryStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingProvisionSummaryStatus.REQUESTED), "move");
    }
}
