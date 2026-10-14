package com.acme.finance.regreport.filing.filingbaseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingFilingBaselineStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingFilingBaselineStore store = RollingFilingBaselineStores.newMemoryRollingFilingBaselineStore();
        RollingFilingBaseline item = RollingFilingBaselines.newRollingFilingBaseline("code-72", "label-834");
        store.save(item);
        RollingFilingBaseline found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
