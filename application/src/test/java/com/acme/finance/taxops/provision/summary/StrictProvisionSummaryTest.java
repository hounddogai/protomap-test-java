package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictProvisionSummaryTest {
    @Test
    void startsInOpen() {
        StrictProvisionSummary item = StrictProvisionSummaries.newStrictProvisionSummary("code-893", "name-246");
        assertEquals(StrictProvisionSummaryStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        StrictProvisionSummary item = StrictProvisionSummaries.newStrictProvisionSummary("code-893", "name-246");
        try {
            item.moveTo(StrictProvisionSummaryStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictProvisionSummaryStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        StrictProvisionSummary item = StrictProvisionSummaries.newStrictProvisionSummary("code-893", "name-246");
        item.setStatus(StrictProvisionSummaryStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictProvisionSummaryStatus.OPEN), "move");
    }
}
