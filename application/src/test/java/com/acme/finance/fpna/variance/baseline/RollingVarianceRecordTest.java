package com.acme.finance.fpna.variance.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingVarianceRecordTest {
    @Test
    void startsInRequested() {
        RollingVarianceRecord item = RollingVarianceRecords.newRollingVarianceRecord("code-298", "name-377");
        assertEquals(RollingVarianceRecordStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        RollingVarianceRecord item = RollingVarianceRecords.newRollingVarianceRecord("code-298", "name-377");
        try {
            item.moveTo(RollingVarianceRecordStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingVarianceRecordStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RollingVarianceRecord item = RollingVarianceRecords.newRollingVarianceRecord("code-298", "name-377");
        item.setStatus(RollingVarianceRecordStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingVarianceRecordStatus.REQUESTED), "move");
    }
}
