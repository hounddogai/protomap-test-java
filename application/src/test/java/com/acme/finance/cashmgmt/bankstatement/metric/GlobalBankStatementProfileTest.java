package com.acme.finance.cashmgmt.bankstatement.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalBankStatementProfileTest {
    @Test
    void startsInOpen() {
        GlobalBankStatementProfile item = GlobalBankStatementProfiles.newGlobalBankStatementProfile("code-469", "title-25");
        assertEquals(GlobalBankStatementProfileStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        GlobalBankStatementProfile item = GlobalBankStatementProfiles.newGlobalBankStatementProfile("code-469", "title-25");
        try {
            item.moveTo(GlobalBankStatementProfileStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalBankStatementProfileStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        GlobalBankStatementProfile item = GlobalBankStatementProfiles.newGlobalBankStatementProfile("code-469", "title-25");
        item.setStatus(GlobalBankStatementProfileStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalBankStatementProfileStatus.OPEN), "move");
    }
}
