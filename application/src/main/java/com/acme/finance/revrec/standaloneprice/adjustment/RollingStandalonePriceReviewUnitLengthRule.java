package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.ArrayList;
import java.util.List;

public record RollingStandalonePriceReviewUnitLengthRule(int maxLength) implements RollingStandalonePriceReviewRule {
    @Override
    public List<String> check(RollingStandalonePriceReview item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
