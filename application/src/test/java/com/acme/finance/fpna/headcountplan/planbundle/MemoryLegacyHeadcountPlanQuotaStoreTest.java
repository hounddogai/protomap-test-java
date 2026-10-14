package com.acme.finance.fpna.headcountplan.planbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLegacyHeadcountPlanQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        LegacyHeadcountPlanQuotaStore store = LegacyHeadcountPlanQuotaStores.newMemoryLegacyHeadcountPlanQuotaStore();
        LegacyHeadcountPlanQuota item = LegacyHeadcountPlanQuotas.newLegacyHeadcountPlanQuota("code-864", "name-610");
        store.save(item);
        LegacyHeadcountPlanQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
