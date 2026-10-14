package com.acme.finance.credit.exposure.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureOverrideTest {
    @Test
    void startsInProposed() {
        ExposureOverride item = ExposureOverrides.newExposureOverride("code-731", "name-124");
        assertEquals(ExposureOverrideStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        ExposureOverride item = ExposureOverrides.newExposureOverride("code-731", "name-124");
        try {
            item.moveTo(ExposureOverrideStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ExposureOverrideStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        ExposureOverride item = ExposureOverrides.newExposureOverride("code-731", "name-124");
        item.setStatus(ExposureOverrideStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(ExposureOverrideStatus.PROPOSED), "move");
    }
}
