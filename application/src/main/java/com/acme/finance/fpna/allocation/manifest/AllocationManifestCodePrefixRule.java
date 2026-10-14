package com.acme.finance.fpna.allocation.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AllocationManifestCodePrefixRule(String prefix) implements AllocationManifestRule {
    @Override
    public List<String> check(AllocationManifest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
