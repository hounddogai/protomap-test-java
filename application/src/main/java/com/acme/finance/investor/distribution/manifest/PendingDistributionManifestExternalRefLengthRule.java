package com.acme.finance.investor.distribution.manifest;

import java.util.ArrayList;
import java.util.List;

public record PendingDistributionManifestExternalRefLengthRule(
        int maxLength) implements PendingDistributionManifestRule {
    @Override
    public List<String> check(PendingDistributionManifest item) {
        int size = item.getExternalRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("external ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
