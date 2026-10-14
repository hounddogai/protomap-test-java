package com.acme.finance.spendctl.purchasecard.cardscore;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardForecastSequenceRangeRule(int min, int max) implements PurchaseCardForecastRule {
    @Override
    public List<String> check(PurchaseCardForecast item) {
        int value = item.getSequence();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("sequence %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
