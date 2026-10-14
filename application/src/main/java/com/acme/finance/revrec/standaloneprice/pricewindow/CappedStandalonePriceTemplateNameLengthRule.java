package com.acme.finance.revrec.standaloneprice.pricewindow;

import java.util.ArrayList;
import java.util.List;

public record CappedStandalonePriceTemplateNameLengthRule(int maxLength) implements CappedStandalonePriceTemplateRule {
    @Override
    public List<String> check(CappedStandalonePriceTemplate item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
