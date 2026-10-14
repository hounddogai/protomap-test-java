package com.acme.finance.credit.creditline.plan;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineProfileTest {
    @Test
    void startsInCreated() {
        CreditLineProfile item = CreditLineProfiles.newCreditLineProfile("code-641", "label-790");
        assertEquals(CreditLineProfileStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        CreditLineProfile item = CreditLineProfiles.newCreditLineProfile("code-641", "label-790");
        try {
            item.moveTo(CreditLineProfileStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineProfileStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CreditLineProfile item = CreditLineProfiles.newCreditLineProfile("code-641", "label-790");
        item.setStatus(CreditLineProfileStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineProfileStatus.CREATED), "move");
    }
}
