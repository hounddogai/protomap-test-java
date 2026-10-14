package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryContractNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        ContractNoticeStore store = ContractNoticeStores.newMemoryContractNoticeStore();
        ContractNotice item = ContractNotices.newContractNotice("code-508", "name-693");
        store.save(item);
        ContractNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
