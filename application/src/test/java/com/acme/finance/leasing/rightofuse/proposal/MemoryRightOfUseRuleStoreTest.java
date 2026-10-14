package com.acme.finance.leasing.rightofuse.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRightOfUseRuleStoreTest {
    @Test
    void findsWhatItSaved() {
        RightOfUseRuleStore store = RightOfUseRuleStores.newMemoryRightOfUseRuleStore();
        RightOfUseRule item = RightOfUseRules.newRightOfUseRule("code-16", "label-50");
        store.save(item);
        RightOfUseRule found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
