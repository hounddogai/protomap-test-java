package com.acme.finance.credit.exposure.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureExceptionTest {
    @Test
    void startsInRequested() {
        ExposureException item = ExposureExceptions.newExposureException("code-938", "title-576");
        assertEquals(ExposureExceptionStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        ExposureException item = ExposureExceptions.newExposureException("code-938", "title-576");
        try {
            item.moveTo(ExposureExceptionStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ExposureExceptionStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ExposureException item = ExposureExceptions.newExposureException("code-938", "title-576");
        item.setStatus(ExposureExceptionStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ExposureExceptionStatus.REQUESTED), "move");
    }
}
