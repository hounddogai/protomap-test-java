package com.acme.finance.leasing.lease.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LeaseTemplateTest {
    @Test
    void startsInProposed() {
        LeaseTemplate item = LeaseTemplates.newLeaseTemplate("code-265", "name-929");
        assertEquals(LeaseTemplateStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        LeaseTemplate item = LeaseTemplates.newLeaseTemplate("code-265", "name-929");
        try {
            item.moveTo(LeaseTemplateStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LeaseTemplateStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LeaseTemplate item = LeaseTemplates.newLeaseTemplate("code-265", "name-929");
        item.setStatus(LeaseTemplateStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LeaseTemplateStatus.PROPOSED), "move");
    }
}
