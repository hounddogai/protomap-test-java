package com.acme.finance.spendctl.approvalchain.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ApprovalChainPreferenceTest {
    @Test
    void startsInRequested() {
        ApprovalChainPreference item = ApprovalChainPreferences.newApprovalChainPreference("code-606", "name-127");
        assertEquals(ApprovalChainPreferenceStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ApprovalChainPreference item = ApprovalChainPreferences.newApprovalChainPreference("code-606", "name-127");
        try {
            item.moveTo(ApprovalChainPreferenceStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ApprovalChainPreferenceStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ApprovalChainPreference item = ApprovalChainPreferences.newApprovalChainPreference("code-606", "name-127");
        item.setStatus(ApprovalChainPreferenceStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ApprovalChainPreferenceStatus.REQUESTED), "move");
    }
}
