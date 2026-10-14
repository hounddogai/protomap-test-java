package com.acme.finance.fpna.driver.driveroverride;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDriverProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        DriverProposalStore store = DriverProposalStores.newMemoryDriverProposalStore();
        DriverProposal item = DriverProposals.newDriverProposal("code-108", "label-931");
        store.save(item);
        DriverProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
