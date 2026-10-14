package com.acme.finance.revrec.standaloneprice.quota;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceQuotaCategoryLengthRule(int maxLength) implements StandalonePriceQuotaRule {
    @Override
    public List<String> check(StandalonePriceQuota item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
