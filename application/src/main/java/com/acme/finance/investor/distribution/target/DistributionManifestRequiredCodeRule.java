package com.acme.finance.investor.distribution.target;

import java.util.ArrayList;
import java.util.List;

public record DistributionManifestRequiredCodeRule(String message) implements DistributionManifestRule {
    @Override
    public List<String> check(DistributionManifest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
