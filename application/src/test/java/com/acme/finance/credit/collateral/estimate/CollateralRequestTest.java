package com.acme.finance.credit.collateral.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralRequestTest {
    @Test
    void startsInIdle() {
        CollateralRequest item = CollateralRequests.newCollateralRequest("code-211", "name-907");
        assertEquals(CollateralRequestStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        CollateralRequest item = CollateralRequests.newCollateralRequest("code-211", "name-907");
        try {
            item.moveTo(CollateralRequestStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CollateralRequestStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        CollateralRequest item = CollateralRequests.newCollateralRequest("code-211", "name-907");
        item.setStatus(CollateralRequestStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CollateralRequestStatus.IDLE), "move");
    }
}
