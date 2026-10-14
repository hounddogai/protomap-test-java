package com.acme.finance.revrec.deferral.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralRuleTest {
    @Test
    void startsInNew() {
        DeferralRule item = DeferralRules.newDeferralRule("code-128", "label-153");
        assertEquals(DeferralRuleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        DeferralRule item = DeferralRules.newDeferralRule("code-128", "label-153");
        try {
            item.moveTo(DeferralRuleStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralRuleStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        DeferralRule item = DeferralRules.newDeferralRule("code-128", "label-153");
        item.setStatus(DeferralRuleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralRuleStatus.NEW), "move");
    }
}
