package com.acme.finance.regreport.submission.submissionmetric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySubmissionForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        SubmissionForecastStore store = SubmissionForecastStores.newMemorySubmissionForecastStore();
        SubmissionForecast item = SubmissionForecasts.newSubmissionForecast("code-983", "label-160");
        store.save(item);
        SubmissionForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
