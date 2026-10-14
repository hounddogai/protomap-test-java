package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.ArrayList;
import java.util.List;

public record FallbackDistributionManifestRequiredExternalRefRule(
        String message) implements FallbackDistributionManifestRule {
    @Override
    public List<String> check(FallbackDistributionManifest item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
