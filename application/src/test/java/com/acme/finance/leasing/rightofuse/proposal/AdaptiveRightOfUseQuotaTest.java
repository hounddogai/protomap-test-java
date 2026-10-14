package com.acme.finance.leasing.rightofuse.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveRightOfUseQuotaTest {
    @Test
    void startsInOpen() {
        AdaptiveRightOfUseQuota item = AdaptiveRightOfUseQuotas.newAdaptiveRightOfUseQuota("code-906", "title-952");
        assertEquals(AdaptiveRightOfUseQuotaStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        AdaptiveRightOfUseQuota item = AdaptiveRightOfUseQuotas.newAdaptiveRightOfUseQuota("code-906", "title-952");
        try {
            item.moveTo(AdaptiveRightOfUseQuotaStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveRightOfUseQuotaStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        AdaptiveRightOfUseQuota item = AdaptiveRightOfUseQuotas.newAdaptiveRightOfUseQuota("code-906", "title-952");
        item.setStatus(AdaptiveRightOfUseQuotaStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveRightOfUseQuotaStatus.OPEN), "move");
    }
}
