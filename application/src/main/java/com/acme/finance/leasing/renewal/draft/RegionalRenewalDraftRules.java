package com.acme.finance.leasing.renewal.draft;

import java.util.ArrayList;
import java.util.List;

public final class RegionalRenewalDraftRules {
    private RegionalRenewalDraftRules() {}

    public static RegionalRenewalDraftValidator defaultRegionalRenewalDraftValidator() {
        return new RegionalRenewalDraftValidator(
                new ArrayList<>(List.of(
                        new RegionalRenewalDraftLabelLengthRule(255),
                        new RegionalRenewalDraftCodePrefixRule("OPS"),
                        new RegionalRenewalDraftAllowedCodeRule(new ArrayList<>(List.of("batched", "pending"))),
                        new RegionalRenewalDraftRequiredCodeRule("regional renewal draft needs an entry"),
                        new RegionalRenewalDraftFloorValueRangeRule(0.2, 1337.8),
                        new RegionalRenewalDraftExposureRangeRule(8.0, 2250.7))));
    }
}
