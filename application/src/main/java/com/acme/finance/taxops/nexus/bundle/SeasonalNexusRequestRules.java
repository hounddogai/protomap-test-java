package com.acme.finance.taxops.nexus.bundle;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalNexusRequestRules {
    private SeasonalNexusRequestRules() {}

    public static SeasonalNexusRequestValidator defaultSeasonalNexusRequestValidator() {
        return new SeasonalNexusRequestValidator(
                new ArrayList<>(List.of(
                        new SeasonalNexusRequestRequiredReviewerRule("seasonal nexus request needs an entry"),
                        new SeasonalNexusRequestReviewerLengthRule(64),
                        new SeasonalNexusRequestTitleLengthRule(80),
                        new SeasonalNexusRequestApprovedGuardRule(9.5),
                        new SeasonalNexusRequestMarginRangeRule(7.9, 3595.8),
                        new SeasonalNexusRequestAllowedCodeRule(new ArrayList<>(List.of("primary", "regional", "strict"))))));
    }
}
