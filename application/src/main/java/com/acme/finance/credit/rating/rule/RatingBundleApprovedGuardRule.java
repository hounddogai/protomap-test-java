package com.acme.finance.credit.rating.rule;

import java.util.ArrayList;
import java.util.List;

public record RatingBundleApprovedGuardRule(int limit) implements RatingBundleRule {
    @Override
    public List<String> check(RatingBundle item) {
        if (item.isApproved() && item.getLimit() > limit) {
            return new ArrayList<>(List.of(
                    String.format("limit %s exceeds %s while approved", item.getLimit(), limit)));
        }
        return new ArrayList<>();
    }
}
