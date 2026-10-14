package com.acme.finance.cashmgmt.pool.template;

import java.util.ArrayList;
import java.util.List;

public record PoolReviewRegionLengthRule(int maxLength) implements PoolReviewRule {
    @Override
    public List<String> check(PoolReview item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
