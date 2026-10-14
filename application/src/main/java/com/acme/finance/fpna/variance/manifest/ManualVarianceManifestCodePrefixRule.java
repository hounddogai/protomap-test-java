package com.acme.finance.fpna.variance.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ManualVarianceManifestCodePrefixRule(String prefix) implements ManualVarianceManifestRule {
    @Override
    public List<String> check(ManualVarianceManifest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
