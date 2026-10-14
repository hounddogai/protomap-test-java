package com.acme.finance.fpna.driver.driveroverride;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverProposalTest {
    @Test
    void startsInCreated() {
        DriverProposal item = DriverProposals.newDriverProposal("code-108", "label-931");
        assertEquals(DriverProposalStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        DriverProposal item = DriverProposals.newDriverProposal("code-108", "label-931");
        try {
            item.moveTo(DriverProposalStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DriverProposalStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        DriverProposal item = DriverProposals.newDriverProposal("code-108", "label-931");
        item.setStatus(DriverProposalStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DriverProposalStatus.CREATED), "move");
    }
}
