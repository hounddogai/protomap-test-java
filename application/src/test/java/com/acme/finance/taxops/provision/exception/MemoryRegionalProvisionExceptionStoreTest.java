package com.acme.finance.taxops.provision.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRegionalProvisionExceptionStoreTest {
    @Test
    void findsWhatItSaved() {
        RegionalProvisionExceptionStore store = RegionalProvisionExceptionStores.newMemoryRegionalProvisionExceptionStore();
        RegionalProvisionException item = RegionalProvisionExceptions.newRegionalProvisionException("code-946", "label-920");
        store.save(item);
        RegionalProvisionException found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
