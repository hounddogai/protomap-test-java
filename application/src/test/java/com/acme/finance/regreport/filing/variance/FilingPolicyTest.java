package com.acme.finance.regreport.filing.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingPolicyTest {
    @Test
    void startsInCreated() {
        FilingPolicy item = FilingPolicies.newFilingPolicy("code-338", "title-633");
        assertEquals(FilingPolicyStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        FilingPolicy item = FilingPolicies.newFilingPolicy("code-338", "title-633");
        try {
            item.moveTo(FilingPolicyStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingPolicyStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        FilingPolicy item = FilingPolicies.newFilingPolicy("code-338", "title-633");
        item.setStatus(FilingPolicyStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingPolicyStatus.CREATED), "move");
    }
}
