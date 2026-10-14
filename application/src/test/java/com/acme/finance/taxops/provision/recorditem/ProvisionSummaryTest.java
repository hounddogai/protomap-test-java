package com.acme.finance.taxops.provision.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionSummaryTest {
    @Test
    void startsInProposed() {
        ProvisionSummary item = ProvisionSummaries.newProvisionSummary("code-548", "title-944");
        assertEquals(ProvisionSummaryStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        ProvisionSummary item = ProvisionSummaries.newProvisionSummary("code-548", "title-944");
        try {
            item.moveTo(ProvisionSummaryStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ProvisionSummaryStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ProvisionSummary item = ProvisionSummaries.newProvisionSummary("code-548", "title-944");
        item.setStatus(ProvisionSummaryStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ProvisionSummaryStatus.PROPOSED), "move");
    }
}
