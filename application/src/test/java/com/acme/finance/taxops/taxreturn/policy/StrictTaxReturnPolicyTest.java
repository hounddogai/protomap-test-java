package com.acme.finance.taxops.taxreturn.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictTaxReturnPolicyTest {
    @Test
    void startsInDraft() {
        StrictTaxReturnPolicy item = StrictTaxReturnPolicies.newStrictTaxReturnPolicy("code-489", "title-587");
        assertEquals(StrictTaxReturnPolicyStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        StrictTaxReturnPolicy item = StrictTaxReturnPolicies.newStrictTaxReturnPolicy("code-489", "title-587");
        try {
            item.moveTo(StrictTaxReturnPolicyStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StrictTaxReturnPolicyStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        StrictTaxReturnPolicy item = StrictTaxReturnPolicies.newStrictTaxReturnPolicy("code-489", "title-587");
        item.setStatus(StrictTaxReturnPolicyStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StrictTaxReturnPolicyStatus.DRAFT), "move");
    }
}
