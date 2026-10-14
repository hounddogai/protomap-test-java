package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BankStatementProposalTest {
    @Test
    void startsInRequested() {
        BankStatementProposal item = BankStatementProposals.newBankStatementProposal("code-968", "title-591");
        assertEquals(BankStatementProposalStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        BankStatementProposal item = BankStatementProposals.newBankStatementProposal("code-968", "title-591");
        try {
            item.moveTo(BankStatementProposalStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BankStatementProposalStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        BankStatementProposal item = BankStatementProposals.newBankStatementProposal("code-968", "title-591");
        item.setStatus(BankStatementProposalStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BankStatementProposalStatus.REQUESTED), "move");
    }
}
