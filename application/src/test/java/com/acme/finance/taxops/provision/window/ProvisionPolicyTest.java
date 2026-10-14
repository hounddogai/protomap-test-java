package com.acme.finance.taxops.provision.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionPolicyTest {
    @Test
    void startsInRequested() {
        ProvisionPolicy item = ProvisionPolicies.newProvisionPolicy("code-134", "title-531");
        assertEquals(ProvisionPolicyStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToExpired() {
        ProvisionPolicy item = ProvisionPolicies.newProvisionPolicy("code-134", "title-531");
        try {
            item.moveTo(ProvisionPolicyStatus.EXPIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ProvisionPolicyStatus.EXPIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ProvisionPolicy item = ProvisionPolicies.newProvisionPolicy("code-134", "title-531");
        item.setStatus(ProvisionPolicyStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ProvisionPolicyStatus.REQUESTED), "move");
    }
}
