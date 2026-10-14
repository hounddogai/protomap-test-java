package com.acme.finance.cashmgmt.sweep.manifest;

import java.util.ArrayList;
import java.util.List;

public record SweepManifestRequiredCodeRule(String message) implements SweepManifestRule {
    @Override
    public List<String> check(SweepManifest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
