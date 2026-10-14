package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.ArrayList;
import java.util.List;

public record BatchedStandalonePriceClaimDescriptionLengthRule(
        int maxLength) implements BatchedStandalonePriceClaimRule {
    @Override
    public List<String> check(BatchedStandalonePriceClaim item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
