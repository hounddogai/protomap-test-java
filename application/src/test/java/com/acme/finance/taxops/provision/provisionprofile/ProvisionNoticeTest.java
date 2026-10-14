package com.acme.finance.taxops.provision.provisionprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionNoticeTest {
    @Test
    void startsInOpen() {
        ProvisionNotice item = ProvisionNotices.newProvisionNotice("code-723", "label-916");
        assertEquals(ProvisionNoticeStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        ProvisionNotice item = ProvisionNotices.newProvisionNotice("code-723", "label-916");
        try {
            item.moveTo(ProvisionNoticeStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ProvisionNoticeStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ProvisionNotice item = ProvisionNotices.newProvisionNotice("code-723", "label-916");
        item.setStatus(ProvisionNoticeStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ProvisionNoticeStatus.OPEN), "move");
    }
}
