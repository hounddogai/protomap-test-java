package com.acme.finance.taxops.provision.provisionthreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ProvisionRuleTest {
    @Test
    void startsInNew() {
        ProvisionRule item = ProvisionRules.newProvisionRule("code-569", "label-408");
        assertEquals(ProvisionRuleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        ProvisionRule item = ProvisionRules.newProvisionRule("code-569", "label-408");
        try {
            item.moveTo(ProvisionRuleStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ProvisionRuleStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        ProvisionRule item = ProvisionRules.newProvisionRule("code-569", "label-408");
        item.setStatus(ProvisionRuleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ProvisionRuleStatus.NEW), "move");
    }
}
