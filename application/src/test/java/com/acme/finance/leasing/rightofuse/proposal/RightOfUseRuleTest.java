package com.acme.finance.leasing.rightofuse.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseRuleTest {
    @Test
    void startsInCreated() {
        RightOfUseRule item = RightOfUseRules.newRightOfUseRule("code-16", "label-50");
        assertEquals(RightOfUseRuleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        RightOfUseRule item = RightOfUseRules.newRightOfUseRule("code-16", "label-50");
        try {
            item.moveTo(RightOfUseRuleStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUseRuleStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RightOfUseRule item = RightOfUseRules.newRightOfUseRule("code-16", "label-50");
        item.setStatus(RightOfUseRuleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUseRuleStatus.CREATED), "move");
    }
}
