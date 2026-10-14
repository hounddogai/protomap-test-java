package com.acme.finance.leasing.rightofuse.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveRightOfUseQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveRightOfUseQuotaStore store = AdaptiveRightOfUseQuotaStores.newMemoryAdaptiveRightOfUseQuotaStore();
        AdaptiveRightOfUseQuota item = AdaptiveRightOfUseQuotas.newAdaptiveRightOfUseQuota("code-906", "title-952");
        store.save(item);
        AdaptiveRightOfUseQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
