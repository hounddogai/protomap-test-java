package com.acme.finance.spendctl.spendlimit.allocation;

import java.util.ArrayList;
import java.util.List;

public final class RegionalSpendLimitManifestRules {
    private RegionalSpendLimitManifestRules() {}

    public static RegionalSpendLimitManifestValidator defaultRegionalSpendLimitManifestValidator() {
        return new RegionalSpendLimitManifestValidator(
                new ArrayList<>(List.of(
                        new RegionalSpendLimitManifestAllowedNameRule(
                                new ArrayList<>(List.of("fallback", "fallback", "adaptive"))),
                        new RegionalSpendLimitManifestRateRangeRule(5.4, 1705.6),
                        new RegionalSpendLimitManifestRatioRangeRule(5.2, 2013.9),
                        new RegionalSpendLimitManifestFloorValueRangeRule(4.4, 4356.9),
                        new RegionalSpendLimitManifestRequiredNameRule("regional spend limit manifest needs this field"),
                        new RegionalSpendLimitManifestCodeLengthRule(1000))));
    }
}
