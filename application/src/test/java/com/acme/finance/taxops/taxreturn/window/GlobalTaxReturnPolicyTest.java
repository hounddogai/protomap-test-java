package com.acme.finance.taxops.taxreturn.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalTaxReturnPolicyTest {
    @Test
    void startsInOpen() {
        GlobalTaxReturnPolicy item = GlobalTaxReturnPolicies.newGlobalTaxReturnPolicy("code-288", "name-391");
        assertEquals(GlobalTaxReturnPolicyStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        GlobalTaxReturnPolicy item = GlobalTaxReturnPolicies.newGlobalTaxReturnPolicy("code-288", "name-391");
        try {
            item.moveTo(GlobalTaxReturnPolicyStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalTaxReturnPolicyStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        GlobalTaxReturnPolicy item = GlobalTaxReturnPolicies.newGlobalTaxReturnPolicy("code-288", "name-391");
        item.setStatus(GlobalTaxReturnPolicyStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalTaxReturnPolicyStatus.OPEN), "move");
    }
}
