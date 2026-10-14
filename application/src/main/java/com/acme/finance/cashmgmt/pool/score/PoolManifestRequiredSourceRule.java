package com.acme.finance.cashmgmt.pool.score;

import java.util.ArrayList;
import java.util.List;

public record PoolManifestRequiredSourceRule(String message) implements PoolManifestRule {
    @Override
    public List<String> check(PoolManifest item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
