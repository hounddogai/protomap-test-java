package com.acme.finance.revrec.deferral.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralMappingTest {
    @Test
    void startsInOpen() {
        DeferralMapping item = DeferralMappings.newDeferralMapping("code-604", "label-222");
        assertEquals(DeferralMappingStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        DeferralMapping item = DeferralMappings.newDeferralMapping("code-604", "label-222");
        try {
            item.moveTo(DeferralMappingStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralMappingStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        DeferralMapping item = DeferralMappings.newDeferralMapping("code-604", "label-222");
        item.setStatus(DeferralMappingStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralMappingStatus.OPEN), "move");
    }
}
