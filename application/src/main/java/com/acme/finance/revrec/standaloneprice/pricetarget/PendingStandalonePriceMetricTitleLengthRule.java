package com.acme.finance.revrec.standaloneprice.pricetarget;

import java.util.ArrayList;
import java.util.List;

public record PendingStandalonePriceMetricTitleLengthRule(int maxLength) implements PendingStandalonePriceMetricRule {
    @Override
    public List<String> check(PendingStandalonePriceMetric item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
