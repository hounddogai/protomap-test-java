package com.acme.finance.cashmgmt.pool.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PoolPreferenceTest {
    @Test
    void startsInCreated() {
        PoolPreference item = PoolPreferences.newPoolPreference("code-814", "title-370");
        assertEquals(PoolPreferenceStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        PoolPreference item = PoolPreferences.newPoolPreference("code-814", "title-370");
        try {
            item.moveTo(PoolPreferenceStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PoolPreferenceStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PoolPreference item = PoolPreferences.newPoolPreference("code-814", "title-370");
        item.setStatus(PoolPreferenceStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PoolPreferenceStatus.CREATED), "move");
    }
}
