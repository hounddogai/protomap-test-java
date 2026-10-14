package com.acme.finance.revrec.standaloneprice.metric;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceMetricCodeLengthRule(int maxLength) implements StandalonePriceMetricRule {
    @Override
    public List<String> check(StandalonePriceMetric item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
