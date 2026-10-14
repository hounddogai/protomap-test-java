package com.acme.finance.investor.distribution.distributionsnapshot;

import java.util.ArrayList;
import java.util.List;

public record LenientDistributionManifestRequiredTitleRule(String message) implements LenientDistributionManifestRule {
    @Override
    public List<String> check(LenientDistributionManifest item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
