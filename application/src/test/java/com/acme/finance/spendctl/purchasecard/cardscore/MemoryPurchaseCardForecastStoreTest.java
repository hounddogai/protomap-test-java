package com.acme.finance.spendctl.purchasecard.cardscore;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryPurchaseCardForecastStoreTest {
    @Test
    void findsWhatItSaved() {
        PurchaseCardForecastStore store = PurchaseCardForecastStores.newMemoryPurchaseCardForecastStore();
        PurchaseCardForecast item = PurchaseCardForecasts.newPurchaseCardForecast("code-153", "title-384");
        store.save(item);
        PurchaseCardForecast found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
