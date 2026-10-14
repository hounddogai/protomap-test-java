package com.acme.finance.regreport.template.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTemplateProfileStoreTest {
    @Test
    void findsWhatItSaved() {
        TemplateProfileStore store = TemplateProfileStores.newMemoryTemplateProfileStore();
        TemplateProfile item = TemplateProfiles.newTemplateProfile("code-799", "title-751");
        store.save(item);
        TemplateProfile found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
