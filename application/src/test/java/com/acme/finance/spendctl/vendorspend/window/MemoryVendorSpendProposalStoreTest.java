package com.acme.finance.spendctl.vendorspend.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryVendorSpendProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        VendorSpendProposalStore store = VendorSpendProposalStores.newMemoryVendorSpendProposalStore();
        VendorSpendProposal item = VendorSpendProposals.newVendorSpendProposal("code-777", "title-394");
        store.save(item);
        VendorSpendProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
