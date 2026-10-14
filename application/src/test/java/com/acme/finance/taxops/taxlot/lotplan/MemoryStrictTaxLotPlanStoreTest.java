package com.acme.finance.taxops.taxlot.lotplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictTaxLotPlanStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictTaxLotPlanStore store = StrictTaxLotPlanStores.newMemoryStrictTaxLotPlanStore();
        StrictTaxLotPlan item = StrictTaxLotPlans.newStrictTaxLotPlan("code-75", "label-531");
        store.save(item);
        StrictTaxLotPlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
