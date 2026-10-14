package com.acme.finance.spendctl.purchasecard.cardscore;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PurchaseCardForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PurchaseCardForecastEngine engine = PurchaseCardForecastEngines.defaultPurchaseCardForecastEngine(Flags.newRegistry());
        PurchaseCardForecast item = PurchaseCardForecasts.newPurchaseCardForecast("code-153", "title-384");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
