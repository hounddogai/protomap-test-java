package com.acme.finance.regreport.template.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingTemplatePolicyTest {
    @Test
    void startsInRequested() {
        RollingTemplatePolicy item = RollingTemplatePolicies.newRollingTemplatePolicy("code-434", "label-915");
        assertEquals(RollingTemplatePolicyStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        RollingTemplatePolicy item = RollingTemplatePolicies.newRollingTemplatePolicy("code-434", "label-915");
        try {
            item.moveTo(RollingTemplatePolicyStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingTemplatePolicyStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RollingTemplatePolicy item = RollingTemplatePolicies.newRollingTemplatePolicy("code-434", "label-915");
        item.setStatus(RollingTemplatePolicyStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingTemplatePolicyStatus.REQUESTED), "move");
    }
}
