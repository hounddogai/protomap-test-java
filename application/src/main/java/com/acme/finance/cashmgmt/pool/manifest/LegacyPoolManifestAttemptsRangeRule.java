package com.acme.finance.cashmgmt.pool.manifest;

import java.util.ArrayList;
import java.util.List;

public record LegacyPoolManifestAttemptsRangeRule(int min, int max) implements LegacyPoolManifestRule {
    @Override
    public List<String> check(LegacyPoolManifest item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
