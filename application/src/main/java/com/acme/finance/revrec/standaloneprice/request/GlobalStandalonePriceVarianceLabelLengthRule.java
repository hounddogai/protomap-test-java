package com.acme.finance.revrec.standaloneprice.request;

import java.util.ArrayList;
import java.util.List;

public record GlobalStandalonePriceVarianceLabelLengthRule(int maxLength) implements GlobalStandalonePriceVarianceRule {
    @Override
    public List<String> check(GlobalStandalonePriceVariance item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
