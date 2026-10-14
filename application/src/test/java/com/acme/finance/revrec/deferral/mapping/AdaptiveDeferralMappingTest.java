package com.acme.finance.revrec.deferral.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveDeferralMappingTest {
    @Test
    void startsInRequested() {
        AdaptiveDeferralMapping item = AdaptiveDeferralMappings.newAdaptiveDeferralMapping("code-313", "name-734");
        assertEquals(AdaptiveDeferralMappingStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        AdaptiveDeferralMapping item = AdaptiveDeferralMappings.newAdaptiveDeferralMapping("code-313", "name-734");
        try {
            item.moveTo(AdaptiveDeferralMappingStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveDeferralMappingStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        AdaptiveDeferralMapping item = AdaptiveDeferralMappings.newAdaptiveDeferralMapping("code-313", "name-734");
        item.setStatus(AdaptiveDeferralMappingStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveDeferralMappingStatus.REQUESTED), "move");
    }
}
