package com.acme.finance.cashmgmt.pool.slot;

import java.util.ArrayList;
import java.util.List;

public record PoolDigestRequiredReviewerRule(String message) implements PoolDigestRule {
    @Override
    public List<String> check(PoolDigest item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
