package com.acme.finance.credit.rating.ratingwindow;

import java.util.ArrayList;
import java.util.List;

public record RatingDigestRequiredFiscalPeriodRule(String message) implements RatingDigestRule {
    @Override
    public List<String> check(RatingDigest item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
