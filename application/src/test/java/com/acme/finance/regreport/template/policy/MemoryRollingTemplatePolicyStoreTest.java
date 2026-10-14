package com.acme.finance.regreport.template.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingTemplatePolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingTemplatePolicyStore store = RollingTemplatePolicyStores.newMemoryRollingTemplatePolicyStore();
        RollingTemplatePolicy item = RollingTemplatePolicies.newRollingTemplatePolicy("code-434", "label-915");
        store.save(item);
        RollingTemplatePolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
