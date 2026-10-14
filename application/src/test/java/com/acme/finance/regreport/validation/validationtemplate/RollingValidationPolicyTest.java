package com.acme.finance.regreport.validation.validationtemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingValidationPolicyTest {
    @Test
    void startsInOpen() {
        RollingValidationPolicy item = RollingValidationPolicies.newRollingValidationPolicy("code-314", "label-897");
        assertEquals(RollingValidationPolicyStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        RollingValidationPolicy item = RollingValidationPolicies.newRollingValidationPolicy("code-314", "label-897");
        try {
            item.moveTo(RollingValidationPolicyStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingValidationPolicyStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RollingValidationPolicy item = RollingValidationPolicies.newRollingValidationPolicy("code-314", "label-897");
        item.setStatus(RollingValidationPolicyStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingValidationPolicyStatus.OPEN), "move");
    }
}
