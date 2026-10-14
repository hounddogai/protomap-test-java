package com.acme.finance.revrec.standaloneprice.window;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceReviewPhoneLengthRule(int maxLength) implements StandalonePriceReviewRule {
    @Override
    public List<String> check(StandalonePriceReview item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
