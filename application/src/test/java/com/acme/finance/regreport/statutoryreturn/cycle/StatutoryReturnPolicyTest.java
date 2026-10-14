package com.acme.finance.regreport.statutoryreturn.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnPolicyTest {
    @Test
    void startsInCreated() {
        StatutoryReturnPolicy item = StatutoryReturnPolicies.newStatutoryReturnPolicy("code-292", "title-745");
        assertEquals(StatutoryReturnPolicyStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        StatutoryReturnPolicy item = StatutoryReturnPolicies.newStatutoryReturnPolicy("code-292", "title-745");
        try {
            item.moveTo(StatutoryReturnPolicyStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StatutoryReturnPolicyStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        StatutoryReturnPolicy item = StatutoryReturnPolicies.newStatutoryReturnPolicy("code-292", "title-745");
        item.setStatus(StatutoryReturnPolicyStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StatutoryReturnPolicyStatus.CREATED), "move");
    }
}
