package com.acme.finance.credit.rating.agreement;

import java.util.ArrayList;
import java.util.List;

public record PendingRatingRequestRegionLengthRule(int maxLength) implements PendingRatingRequestRule {
    @Override
    public List<String> check(PendingRatingRequest item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
