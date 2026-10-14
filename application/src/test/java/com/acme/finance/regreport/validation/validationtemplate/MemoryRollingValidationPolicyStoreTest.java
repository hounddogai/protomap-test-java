package com.acme.finance.regreport.validation.validationtemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingValidationPolicyStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingValidationPolicyStore store = RollingValidationPolicyStores.newMemoryRollingValidationPolicyStore();
        RollingValidationPolicy item = RollingValidationPolicies.newRollingValidationPolicy("code-314", "label-897");
        store.save(item);
        RollingValidationPolicy found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
