package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardForecastFiscalPeriodLengthRule(int maxLength) implements PurchaseCardForecastRule {
    @Override
    public List<String> check(PurchaseCardForecast item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
