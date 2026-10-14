package com.acme.finance.credit.rating.rule;

import java.util.ArrayList;
import java.util.List;

public record RatingBundleRequiredCodeRule(String message) implements RatingBundleRule {
    @Override
    public List<String> check(RatingBundle item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
