package com.acme.finance.regreport.attestation.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAttestationNoticeStoreTest {
    @Test
    void findsWhatItSaved() {
        AttestationNoticeStore store = AttestationNoticeStores.newMemoryAttestationNoticeStore();
        AttestationNotice item = AttestationNotices.newAttestationNotice("code-393", "name-516");
        store.save(item);
        AttestationNotice found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
