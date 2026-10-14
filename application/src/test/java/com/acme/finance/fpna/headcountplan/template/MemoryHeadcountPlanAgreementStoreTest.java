package com.acme.finance.fpna.headcountplan.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryHeadcountPlanAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        HeadcountPlanAgreementStore store = HeadcountPlanAgreementStores.newMemoryHeadcountPlanAgreementStore();
        HeadcountPlanAgreement item = HeadcountPlanAgreements.newHeadcountPlanAgreement("code-269", "name-424");
        store.save(item);
        HeadcountPlanAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
