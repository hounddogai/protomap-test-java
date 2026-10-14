package com.acme.finance.taxops.taxlot.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPrimaryTaxLotThresholdStoreTest {
    @Test
    void findsWhatItSaved() {
        PrimaryTaxLotThresholdStore store = PrimaryTaxLotThresholdStores.newMemoryPrimaryTaxLotThresholdStore();
        PrimaryTaxLotThreshold item = PrimaryTaxLotThresholds.newPrimaryTaxLotThreshold("code-882", "title-7");
        store.save(item);
        PrimaryTaxLotThreshold found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
