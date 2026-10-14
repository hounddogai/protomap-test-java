package com.acme.finance.spendctl.purchasecard.cardscore;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PurchaseCardForecastTest {
    @Test
    void startsInCreated() {
        PurchaseCardForecast item = PurchaseCardForecasts.newPurchaseCardForecast("code-153", "title-384");
        assertEquals(PurchaseCardForecastStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        PurchaseCardForecast item = PurchaseCardForecasts.newPurchaseCardForecast("code-153", "title-384");
        try {
            item.moveTo(PurchaseCardForecastStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PurchaseCardForecastStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PurchaseCardForecast item = PurchaseCardForecasts.newPurchaseCardForecast("code-153", "title-384");
        item.setStatus(PurchaseCardForecastStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PurchaseCardForecastStatus.CREATED), "move");
    }
}
