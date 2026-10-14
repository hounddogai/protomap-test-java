package com.acme.finance.revrec.standaloneprice.pricewindow;

import java.util.ArrayList;
import java.util.List;

public record SeasonalStandalonePriceWindowTitleLengthRule(int maxLength) implements SeasonalStandalonePriceWindowRule {
    @Override
    public List<String> check(SeasonalStandalonePriceWindow item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
