package com.acme.finance.investor.distribution.batch;

import java.util.ArrayList;
import java.util.List;

public record RegionalDistributionManifestTitleLengthRule(int maxLength) implements RegionalDistributionManifestRule {
    @Override
    public List<String> check(RegionalDistributionManifest item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
