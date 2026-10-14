package com.acme.finance.spendctl.approvalchain.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalApprovalChainPreferenceTest {
    @Test
    void startsInNew() {
        GlobalApprovalChainPreference item = GlobalApprovalChainPreferences.newGlobalApprovalChainPreference("code-24", "name-752");
        assertEquals(GlobalApprovalChainPreferenceStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        GlobalApprovalChainPreference item = GlobalApprovalChainPreferences.newGlobalApprovalChainPreference("code-24", "name-752");
        try {
            item.moveTo(GlobalApprovalChainPreferenceStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalApprovalChainPreferenceStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        GlobalApprovalChainPreference item = GlobalApprovalChainPreferences.newGlobalApprovalChainPreference("code-24", "name-752");
        item.setStatus(GlobalApprovalChainPreferenceStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalApprovalChainPreferenceStatus.NEW), "move");
    }
}
