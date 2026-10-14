package com.acme.finance.regreport.attestation.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryAttestationPlanStoreTest {
    @Test
    void findsWhatItSaved() {
        AttestationPlanStore store = AttestationPlanStores.newMemoryAttestationPlanStore();
        AttestationPlan item = AttestationPlans.newAttestationPlan("code-702", "name-959");
        store.save(item);
        AttestationPlan found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
