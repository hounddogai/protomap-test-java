package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.ArrayList;
import java.util.List;

public record FallbackDistributionManifestNameLengthRule(int maxLength) implements FallbackDistributionManifestRule {
    @Override
    public List<String> check(FallbackDistributionManifest item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
