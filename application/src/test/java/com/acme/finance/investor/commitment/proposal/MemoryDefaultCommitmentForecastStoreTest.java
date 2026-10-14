package com.acme.finance.investor.commitment.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryDefaultCommitmentForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        DefaultCommitmentForecastStore store = DefaultCommitmentForecastStores.newMemoryDefaultCommitmentForecastStore();
        DefaultCommitmentForecast item = DefaultCommitmentForecasts.newDefaultCommitmentForecast("code-652", "title-671");
        store.save(item);
        DefaultCommitmentForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
