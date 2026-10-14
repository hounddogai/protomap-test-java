package com.acme.finance.regreport.template.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTemplateAssignmentStoreTest {
    @Test
    void findsWhatItSaved() {
        TemplateAssignmentStore store = TemplateAssignmentStores.newMemoryTemplateAssignmentStore();
        TemplateAssignment item = TemplateAssignments.newTemplateAssignment("code-670", "name-839");
        store.save(item);
        TemplateAssignment found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
