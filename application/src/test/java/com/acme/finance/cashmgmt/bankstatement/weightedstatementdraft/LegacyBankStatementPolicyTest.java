package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyBankStatementPolicyTest {
    @Test
    void startsInRequested() {
        LegacyBankStatementPolicy item = LegacyBankStatementPolicies.newLegacyBankStatementPolicy("code-752", "label-380");
        assertEquals(LegacyBankStatementPolicyStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        LegacyBankStatementPolicy item = LegacyBankStatementPolicies.newLegacyBankStatementPolicy("code-752", "label-380");
        try {
            item.moveTo(LegacyBankStatementPolicyStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyBankStatementPolicyStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LegacyBankStatementPolicy item = LegacyBankStatementPolicies.newLegacyBankStatementPolicy("code-752", "label-380");
        item.setStatus(LegacyBankStatementPolicyStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyBankStatementPolicyStatus.REQUESTED), "move");
    }
}
