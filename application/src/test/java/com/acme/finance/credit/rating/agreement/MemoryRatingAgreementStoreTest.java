package com.acme.finance.credit.rating.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRatingAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        RatingAgreementStore store = RatingAgreementStores.newMemoryRatingAgreementStore();
        RatingAgreement item = RatingAgreements.newRatingAgreement("code-768", "name-877");
        store.save(item);
        RatingAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
