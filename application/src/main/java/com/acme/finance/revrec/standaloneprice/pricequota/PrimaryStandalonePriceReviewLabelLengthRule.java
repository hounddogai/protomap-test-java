package com.acme.finance.revrec.standaloneprice.pricequota;

import java.util.ArrayList;
import java.util.List;

public record PrimaryStandalonePriceReviewLabelLengthRule(int maxLength) implements PrimaryStandalonePriceReviewRule {
    @Override
    public List<String> check(PrimaryStandalonePriceReview item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
