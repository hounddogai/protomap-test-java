package com.acme.finance.revrec.standaloneprice.pricemanifest;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveStandalonePriceQuotaNameLengthRule(int maxLength) implements AdaptiveStandalonePriceQuotaRule {
    @Override
    public List<String> check(AdaptiveStandalonePriceQuota item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
