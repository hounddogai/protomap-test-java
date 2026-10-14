package com.acme.finance.credit.rating.request;

import java.util.ArrayList;
import java.util.List;

public record FallbackRatingBaselineRequiredCounterpartyRule(String message) implements FallbackRatingBaselineRule {
    @Override
    public List<String> check(FallbackRatingBaseline item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
