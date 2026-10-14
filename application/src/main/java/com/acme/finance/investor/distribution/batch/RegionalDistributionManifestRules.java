package com.acme.finance.investor.distribution.batch;

import java.util.ArrayList;
import java.util.List;

public final class RegionalDistributionManifestRules {
    private RegionalDistributionManifestRules() {}

    public static RegionalDistributionManifestValidator defaultRegionalDistributionManifestValidator() {
        return new RegionalDistributionManifestValidator(
                new ArrayList<>(List.of(
                        new RegionalDistributionManifestRevisionRangeRule(64, 1000),
                        new RegionalDistributionManifestTitleLengthRule(120),
                        new RegionalDistributionManifestAllowedCodeRule(new ArrayList<>()),
                        new RegionalDistributionManifestRequiredCategoryRule("regional distribution manifest needs an entry"),
                        new RegionalDistributionManifestUpdatedAtRangeRule(64, 1000))));
    }
}
