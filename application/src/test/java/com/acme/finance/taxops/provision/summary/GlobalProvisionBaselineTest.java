package com.acme.finance.taxops.provision.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalProvisionBaselineTest {
    @Test
    void startsInOpen() {
        GlobalProvisionBaseline item = GlobalProvisionBaselines.newGlobalProvisionBaseline("code-249", "title-466");
        assertEquals(GlobalProvisionBaselineStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        GlobalProvisionBaseline item = GlobalProvisionBaselines.newGlobalProvisionBaseline("code-249", "title-466");
        try {
            item.moveTo(GlobalProvisionBaselineStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalProvisionBaselineStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        GlobalProvisionBaseline item = GlobalProvisionBaselines.newGlobalProvisionBaseline("code-249", "title-466");
        item.setStatus(GlobalProvisionBaselineStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalProvisionBaselineStatus.OPEN), "move");
    }
}
