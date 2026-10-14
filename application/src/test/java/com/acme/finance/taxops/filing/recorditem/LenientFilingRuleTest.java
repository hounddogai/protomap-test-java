package com.acme.finance.taxops.filing.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientFilingRuleTest {
    @Test
    void startsInOpen() {
        LenientFilingRule item = LenientFilingRules.newLenientFilingRule("code-219", "title-190");
        assertEquals(LenientFilingRuleStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        LenientFilingRule item = LenientFilingRules.newLenientFilingRule("code-219", "title-190");
        try {
            item.moveTo(LenientFilingRuleStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientFilingRuleStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        LenientFilingRule item = LenientFilingRules.newLenientFilingRule("code-219", "title-190");
        item.setStatus(LenientFilingRuleStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientFilingRuleStatus.OPEN), "move");
    }
}
