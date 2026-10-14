package com.acme.finance.regreport.attestation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryStrictAttestationQuotaStoreTest {
    @Test
    void findsWhatItSaved() {
        StrictAttestationQuotaStore store = StrictAttestationQuotaStores.newMemoryStrictAttestationQuotaStore();
        StrictAttestationQuota item = StrictAttestationQuotas.newStrictAttestationQuota("code-151", "title-453");
        store.save(item);
        StrictAttestationQuota found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
