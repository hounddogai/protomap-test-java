package com.acme.finance.revrec.standaloneprice.pricewindow;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceBaselineCodeLengthRule(int maxLength) implements StandalonePriceBaselineRule {
    @Override
    public List<String> check(StandalonePriceBaseline item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
