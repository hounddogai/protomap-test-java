package com.acme.finance.revrec.standaloneprice.window;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceReviewCodeLengthRule(int maxLength) implements StandalonePriceReviewRule {
    @Override
    public List<String> check(StandalonePriceReview item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
