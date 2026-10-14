package com.acme.finance.revrec.standaloneprice.pricequota;

import java.util.ArrayList;
import java.util.List;

public record PrimaryStandalonePriceReviewRequiredCodeRule(String message) implements PrimaryStandalonePriceReviewRule {
    @Override
    public List<String> check(PrimaryStandalonePriceReview item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
