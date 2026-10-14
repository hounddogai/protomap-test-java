package com.acme.finance.cashmgmt.pool.score;

import java.util.ArrayList;
import java.util.List;

public record PoolManifestDescriptionLengthRule(int maxLength) implements PoolManifestRule {
    @Override
    public List<String> check(PoolManifest item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
