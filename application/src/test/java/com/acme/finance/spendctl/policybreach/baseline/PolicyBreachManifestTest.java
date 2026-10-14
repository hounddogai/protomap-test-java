package com.acme.finance.spendctl.policybreach.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PolicyBreachManifestTest {
    @Test
    void startsInCreated() {
        PolicyBreachManifest item = PolicyBreachManifests.newPolicyBreachManifest("code-630", "label-284");
        assertEquals(PolicyBreachManifestStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        PolicyBreachManifest item = PolicyBreachManifests.newPolicyBreachManifest("code-630", "label-284");
        try {
            item.moveTo(PolicyBreachManifestStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PolicyBreachManifestStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PolicyBreachManifest item = PolicyBreachManifests.newPolicyBreachManifest("code-630", "label-284");
        item.setStatus(PolicyBreachManifestStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PolicyBreachManifestStatus.CREATED), "move");
    }
}
