package com.acme.finance.spendctl.policybreach.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachDigestTest {
    @Test
    void startsInCreated() {
        PolicyBreachDigest item = PolicyBreachDigests.newPolicyBreachDigest("code-460", "title-426");
        assertEquals(PolicyBreachDigestStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        PolicyBreachDigest item = PolicyBreachDigests.newPolicyBreachDigest("code-460", "title-426");
        try {
            item.moveTo(PolicyBreachDigestStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachDigestStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PolicyBreachDigest item = PolicyBreachDigests.newPolicyBreachDigest("code-460", "title-426");
        item.setStatus(PolicyBreachDigestStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachDigestStatus.CREATED), "move");
    }
}
