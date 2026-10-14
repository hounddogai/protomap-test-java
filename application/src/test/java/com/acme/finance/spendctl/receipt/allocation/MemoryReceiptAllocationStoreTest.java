package com.acme.finance.spendctl.receipt.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryReceiptAllocationStoreTest {
    @Test
    void findsWhatItSaved() {
        ReceiptAllocationStore store = ReceiptAllocationStores.newMemoryReceiptAllocationStore();
        ReceiptAllocation item = ReceiptAllocations.newReceiptAllocation("code-213", "title-497");
        store.save(item);
        ReceiptAllocation found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
