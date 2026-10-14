package com.acme.finance.regreport.attestation.cycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAdaptiveAttestationSlotStoreTest {
    @Test
    void findsWhatItSaved() {
        AdaptiveAttestationSlotStore store = AdaptiveAttestationSlotStores.newMemoryAdaptiveAttestationSlotStore();
        AdaptiveAttestationSlot item = AdaptiveAttestationSlots.newAdaptiveAttestationSlot("code-126", "title-399");
        store.save(item);
        AdaptiveAttestationSlot found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
