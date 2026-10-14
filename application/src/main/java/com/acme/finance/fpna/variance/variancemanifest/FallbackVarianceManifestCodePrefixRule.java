package com.acme.finance.fpna.variance.variancemanifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackVarianceManifestCodePrefixRule(String prefix) implements FallbackVarianceManifestRule {
    @Override
    public List<String> check(FallbackVarianceManifest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
