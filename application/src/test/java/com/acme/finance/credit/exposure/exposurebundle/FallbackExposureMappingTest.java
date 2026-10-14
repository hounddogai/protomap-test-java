package com.acme.finance.credit.exposure.exposurebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FallbackExposureMappingTest {
    @Test
    void startsInRequested() {
        FallbackExposureMapping item = FallbackExposureMappings.newFallbackExposureMapping("code-108", "name-903");
        assertEquals(FallbackExposureMappingStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        FallbackExposureMapping item = FallbackExposureMappings.newFallbackExposureMapping("code-108", "name-903");
        try {
            item.moveTo(FallbackExposureMappingStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FallbackExposureMappingStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        FallbackExposureMapping item = FallbackExposureMappings.newFallbackExposureMapping("code-108", "name-903");
        item.setStatus(FallbackExposureMappingStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FallbackExposureMappingStatus.REQUESTED), "move");
    }
}
