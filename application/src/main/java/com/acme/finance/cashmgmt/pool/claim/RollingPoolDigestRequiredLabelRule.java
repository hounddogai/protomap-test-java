package com.acme.finance.cashmgmt.pool.claim;

import java.util.ArrayList;
import java.util.List;

public record RollingPoolDigestRequiredLabelRule(String message) implements RollingPoolDigestRule {
    @Override
    public List<String> check(RollingPoolDigest item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
