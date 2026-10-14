package com.acme.finance.credit.creditline.profile;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record WeightedCreditLineManifestCodePrefixRule(String prefix) implements WeightedCreditLineManifestRule {
    @Override
    public List<String> check(WeightedCreditLineManifest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
