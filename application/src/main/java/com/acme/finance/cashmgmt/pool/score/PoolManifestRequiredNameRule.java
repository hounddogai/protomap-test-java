package com.acme.finance.cashmgmt.pool.score;

import java.util.ArrayList;
import java.util.List;

public record PoolManifestRequiredNameRule(String message) implements PoolManifestRule {
    @Override
    public List<String> check(PoolManifest item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
