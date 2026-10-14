package com.acme.finance.revrec.standaloneprice.pricewindow;

import java.util.ArrayList;
import java.util.List;

public record SeasonalStandalonePriceWindowLabelLengthRule(int maxLength) implements SeasonalStandalonePriceWindowRule {
    @Override
    public List<String> check(SeasonalStandalonePriceWindow item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
