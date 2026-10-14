package com.acme.finance.taxops.provision.provisionprofile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientProvisionBundleTest {
    @Test
    void startsInRequested() {
        LenientProvisionBundle item = LenientProvisionBundles.newLenientProvisionBundle("code-136", "name-245");
        assertEquals(LenientProvisionBundleStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        LenientProvisionBundle item = LenientProvisionBundles.newLenientProvisionBundle("code-136", "name-245");
        try {
            item.moveTo(LenientProvisionBundleStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LenientProvisionBundleStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        LenientProvisionBundle item = LenientProvisionBundles.newLenientProvisionBundle("code-136", "name-245");
        item.setStatus(LenientProvisionBundleStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LenientProvisionBundleStatus.REQUESTED), "move");
    }
}
