package com.acme.finance.spendctl.spendlimit.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalSpendLimitOverrideTest {
    @Test
    void startsInCreated() {
        GlobalSpendLimitOverride item = GlobalSpendLimitOverrides.newGlobalSpendLimitOverride("code-482", "label-841");
        assertEquals(GlobalSpendLimitOverrideStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        GlobalSpendLimitOverride item = GlobalSpendLimitOverrides.newGlobalSpendLimitOverride("code-482", "label-841");
        try {
            item.moveTo(GlobalSpendLimitOverrideStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalSpendLimitOverrideStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        GlobalSpendLimitOverride item = GlobalSpendLimitOverrides.newGlobalSpendLimitOverride("code-482", "label-841");
        item.setStatus(GlobalSpendLimitOverrideStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalSpendLimitOverrideStatus.CREATED), "move");
    }
}
