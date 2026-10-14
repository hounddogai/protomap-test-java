package com.acme.finance.credit.collateral.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCollateralNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        CollateralNoticeStore store = CollateralNoticeStores.newMemoryCollateralNoticeStore();
        CollateralNotice item = CollateralNotices.newCollateralNotice("code-612", "label-117");
        store.save(item);
        CollateralNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
