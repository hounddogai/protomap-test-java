package com.acme.finance.regreport.template.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTemplateProposalStoreTest {
    @Test
    void findsWhatItSaved() {
        TemplateProposalStore store = TemplateProposalStores.newMemoryTemplateProposalStore();
        TemplateProposal item = TemplateProposals.newTemplateProposal("code-393", "label-56");
        store.save(item);
        TemplateProposal found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
