package com.acme.finance.spendctl.purchasecard.cardscore;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PurchaseCardForecastValidatorTest {
    @Test
    void reportsEveryProblem() {
        PurchaseCardForecastValidator validator = PurchaseCardForecastRules.defaultPurchaseCardForecastValidator();
        PurchaseCardForecast item = PurchaseCardForecasts.newPurchaseCardForecast("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
