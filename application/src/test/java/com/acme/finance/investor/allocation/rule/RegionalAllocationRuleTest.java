package com.acme.finance.investor.allocation.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalAllocationRuleTest {
    @Test
    void startsInOpen() {
        RegionalAllocationRule item = RegionalAllocationRules.newRegionalAllocationRule("code-783", "name-12");
        assertEquals(RegionalAllocationRuleStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        RegionalAllocationRule item = RegionalAllocationRules.newRegionalAllocationRule("code-783", "name-12");
        try {
            item.moveTo(RegionalAllocationRuleStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalAllocationRuleStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RegionalAllocationRule item = RegionalAllocationRules.newRegionalAllocationRule("code-783", "name-12");
        item.setStatus(RegionalAllocationRuleStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalAllocationRuleStatus.OPEN), "move");
    }
}
