package com.acme.finance.credit.rating.request;

import java.util.ArrayList;
import java.util.List;

public record FallbackRatingBaselineLocaleLengthRule(int maxLength) implements FallbackRatingBaselineRule {
    @Override
    public List<String> check(FallbackRatingBaseline item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
