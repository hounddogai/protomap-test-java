package com.acme.finance.revrec.standaloneprice.request;

import java.util.ArrayList;
import java.util.List;

public record PrimaryStandalonePriceRequestRegionLengthRule(
        int maxLength) implements PrimaryStandalonePriceRequestRule {
    @Override
    public List<String> check(PrimaryStandalonePriceRequest item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
