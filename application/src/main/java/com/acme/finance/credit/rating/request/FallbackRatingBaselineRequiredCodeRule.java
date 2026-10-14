package com.acme.finance.credit.rating.request;

import java.util.ArrayList;
import java.util.List;

public record FallbackRatingBaselineRequiredCodeRule(String message) implements FallbackRatingBaselineRule {
    @Override
    public List<String> check(FallbackRatingBaseline item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
