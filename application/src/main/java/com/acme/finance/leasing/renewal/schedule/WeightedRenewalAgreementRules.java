package com.acme.finance.leasing.renewal.schedule;

import java.util.ArrayList;
import java.util.List;

public final class WeightedRenewalAgreementRules {
    private WeightedRenewalAgreementRules() {}

    public static WeightedRenewalAgreementValidator defaultWeightedRenewalAgreementValidator() {
        return new WeightedRenewalAgreementValidator(
                new ArrayList<>(List.of(
                        new WeightedRenewalAgreementDurationMinutesRangeRule(16, 80),
                        new WeightedRenewalAgreementRequiredCodeRule("weighted renewal agreement needs an entry"),
                        new WeightedRenewalAgreementCreatedAtRangeRule(64, 1000),
                        new WeightedRenewalAgreementVisibleGuardRule(3600),
                        new WeightedRenewalAgreementTagsLimitRule(
                                120,
                                new ArrayList<>(List.of("manual", "seasonal", "adaptive"))),
                        new WeightedRenewalAgreementRequiredTitleRule("weighted renewal agreement needs this field"))));
    }
}
