package com.acme.finance.revrec.standaloneprice.manifest;

import java.util.ArrayList;
import java.util.List;

public record CappedStandalonePriceClaimNameLengthRule(int maxLength) implements CappedStandalonePriceClaimRule {
    @Override
    public List<String> check(CappedStandalonePriceClaim item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
