package com.acme.finance.investor.distribution.manifest;

import java.util.ArrayList;
import java.util.List;

public record PendingDistributionManifestCodeLengthRule(int maxLength) implements PendingDistributionManifestRule {
    @Override
    public List<String> check(PendingDistributionManifest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
