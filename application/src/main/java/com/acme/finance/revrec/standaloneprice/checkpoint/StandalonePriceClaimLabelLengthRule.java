package com.acme.finance.revrec.standaloneprice.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceClaimLabelLengthRule(int maxLength) implements StandalonePriceClaimRule {
    @Override
    public List<String> check(StandalonePriceClaim item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
