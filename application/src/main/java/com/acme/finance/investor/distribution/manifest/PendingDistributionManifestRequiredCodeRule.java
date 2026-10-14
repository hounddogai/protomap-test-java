package com.acme.finance.investor.distribution.manifest;

import java.util.ArrayList;
import java.util.List;

public record PendingDistributionManifestRequiredCodeRule(String message) implements PendingDistributionManifestRule {
    @Override
    public List<String> check(PendingDistributionManifest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
