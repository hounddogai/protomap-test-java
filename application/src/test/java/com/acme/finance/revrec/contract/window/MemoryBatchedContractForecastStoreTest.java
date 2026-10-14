package com.acme.finance.revrec.contract.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryBatchedContractForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        BatchedContractForecastStore store = BatchedContractForecastStores.newMemoryBatchedContractForecastStore();
        BatchedContractForecast item = BatchedContractForecasts.newBatchedContractForecast("code-389", "name-740");
        store.save(item);
        BatchedContractForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
