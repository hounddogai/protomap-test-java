package com.acme.finance.investor.nav.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalNavPolicyTest {
    @Test
    void startsInOpen() {
        RegionalNavPolicy item = RegionalNavPolicies.newRegionalNavPolicy("code-123", "name-758");
        assertEquals(RegionalNavPolicyStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        RegionalNavPolicy item = RegionalNavPolicies.newRegionalNavPolicy("code-123", "name-758");
        try {
            item.moveTo(RegionalNavPolicyStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalNavPolicyStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RegionalNavPolicy item = RegionalNavPolicies.newRegionalNavPolicy("code-123", "name-758");
        item.setStatus(RegionalNavPolicyStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalNavPolicyStatus.OPEN), "move");
    }
}
