package com.acme.finance.credit.rating.agreement;

import java.util.ArrayList;
import java.util.List;

public record PendingRatingRequestCodeLengthRule(int maxLength) implements PendingRatingRequestRule {
    @Override
    public List<String> check(PendingRatingRequest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
