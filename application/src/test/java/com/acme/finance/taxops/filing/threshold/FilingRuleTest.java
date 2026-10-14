package com.acme.finance.taxops.filing.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingRuleTest {
    @Test
    void startsInCreated() {
        FilingRule item = FilingRules.newFilingRule("code-944", "label-311");
        assertEquals(FilingRuleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        FilingRule item = FilingRules.newFilingRule("code-944", "label-311");
        try {
            item.moveTo(FilingRuleStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingRuleStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        FilingRule item = FilingRules.newFilingRule("code-944", "label-311");
        item.setStatus(FilingRuleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingRuleStatus.CREATED), "move");
    }
}
