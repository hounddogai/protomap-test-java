package com.acme.finance.credit.rating.agreement;

import java.util.ArrayList;
import java.util.List;

public record PendingRatingRequestRequiredRegionRule(String message) implements PendingRatingRequestRule {
    @Override
    public List<String> check(PendingRatingRequest item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
