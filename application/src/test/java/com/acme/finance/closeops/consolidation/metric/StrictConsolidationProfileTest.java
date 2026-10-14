package com.acme.finance.closeops.consolidation.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictConsolidationProfileTest {
    @Test
    void startsInProposed() {
        StrictConsolidationProfile item = StrictConsolidationProfiles.newStrictConsolidationProfile("code-405", "label-268");
        assertEquals(StrictConsolidationProfileStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        StrictConsolidationProfile item = StrictConsolidationProfiles.newStrictConsolidationProfile("code-405", "label-268");
        try {
            item.moveTo(StrictConsolidationProfileStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictConsolidationProfileStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        StrictConsolidationProfile item = StrictConsolidationProfiles.newStrictConsolidationProfile("code-405", "label-268");
        item.setStatus(StrictConsolidationProfileStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictConsolidationProfileStatus.PROPOSED), "move");
    }
}
