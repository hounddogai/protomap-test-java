package com.acme.finance.credit.collateral.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedCollateralManifestCodePrefixRule(String prefix) implements CappedCollateralManifestRule {
    @Override
    public List<String> check(CappedCollateralManifest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
