package com.acme.finance.revrec.standaloneprice.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StandalonePriceManifestCodePrefixRule(String prefix) implements StandalonePriceManifestRule {
    @Override
    public List<String> check(StandalonePriceManifest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
