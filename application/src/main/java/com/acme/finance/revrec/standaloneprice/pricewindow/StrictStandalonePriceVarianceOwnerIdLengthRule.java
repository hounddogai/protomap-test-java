package com.acme.finance.revrec.standaloneprice.pricewindow;

import java.util.ArrayList;
import java.util.List;

public record StrictStandalonePriceVarianceOwnerIdLengthRule(
        int maxLength) implements StrictStandalonePriceVarianceRule {
    @Override
    public List<String> check(StrictStandalonePriceVariance item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
