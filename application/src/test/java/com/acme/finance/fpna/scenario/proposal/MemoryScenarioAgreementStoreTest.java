package com.acme.finance.fpna.scenario.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryScenarioAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        ScenarioAgreementStore store = ScenarioAgreementStores.newMemoryScenarioAgreementStore();
        ScenarioAgreement item = ScenarioAgreements.newScenarioAgreement("code-318", "label-253");
        store.save(item);
        ScenarioAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
