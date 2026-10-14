package com.acme.finance.closeops.accrual.accrualledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalAccrualAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalAccrualAssignmentStore store = SeasonalAccrualAssignmentStores.newMemorySeasonalAccrualAssignmentStore();
        SeasonalAccrualAssignment item = SeasonalAccrualAssignments.newSeasonalAccrualAssignment("code-972", "title-969");
        store.save(item);
        SeasonalAccrualAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
