package com.acme.finance.investor.distribution.batch;

import java.util.ArrayList;
import java.util.List;

public record RegionalDistributionManifestRequiredCategoryRule(
        String message) implements RegionalDistributionManifestRule {
    @Override
    public List<String> check(RegionalDistributionManifest item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
