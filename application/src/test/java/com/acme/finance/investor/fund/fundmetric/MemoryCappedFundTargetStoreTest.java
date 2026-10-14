package com.acme.finance.investor.fund.fundmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedFundTargetStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedFundTargetStore store = CappedFundTargetStores.newMemoryCappedFundTargetStore();
        CappedFundTarget item = CappedFundTargets.newCappedFundTarget("code-654", "title-628");
        store.save(item);
        CappedFundTarget found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
