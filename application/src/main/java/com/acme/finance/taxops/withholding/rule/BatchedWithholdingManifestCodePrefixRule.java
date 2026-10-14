package com.acme.finance.taxops.withholding.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record BatchedWithholdingManifestCodePrefixRule(String prefix) implements BatchedWithholdingManifestRule {
    @Override
    public List<String> check(BatchedWithholdingManifest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
