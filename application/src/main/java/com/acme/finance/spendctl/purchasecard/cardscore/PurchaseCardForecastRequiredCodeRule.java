package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardForecastRequiredCodeRule(String message) implements PurchaseCardForecastRule {
    @Override
    public List<String> check(PurchaseCardForecast item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
