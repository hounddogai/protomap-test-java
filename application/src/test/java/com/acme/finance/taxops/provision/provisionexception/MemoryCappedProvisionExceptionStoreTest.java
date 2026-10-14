package com.acme.finance.taxops.provision.provisionexception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryCappedProvisionExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        CappedProvisionExceptionStore store = CappedProvisionExceptionStores.newMemoryCappedProvisionExceptionStore();
        CappedProvisionException item = CappedProvisionExceptions.newCappedProvisionException("code-695", "title-329");
        store.save(item);
        CappedProvisionException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
