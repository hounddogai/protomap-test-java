package com.acme.finance.cashmgmt.pool.manifest;

import java.util.ArrayList;
import java.util.List;

public record LegacyPoolManifestRequiredCodeRule(String message) implements LegacyPoolManifestRule {
    @Override
    public List<String> check(LegacyPoolManifest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
