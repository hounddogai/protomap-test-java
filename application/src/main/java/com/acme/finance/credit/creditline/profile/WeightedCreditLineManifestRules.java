package com.acme.finance.credit.creditline.profile;

import java.util.ArrayList;
import java.util.List;

public final class WeightedCreditLineManifestRules {
    private WeightedCreditLineManifestRules() {}

    public static WeightedCreditLineManifestValidator defaultWeightedCreditLineManifestValidator() {
        return new WeightedCreditLineManifestValidator(
                new ArrayList<>(List.of(
                        new WeightedCreditLineManifestCodePrefixRule("Q"),
                        new WeightedCreditLineManifestTitleLengthRule(1000),
                        new WeightedCreditLineManifestRequiredTitleRule("weighted credit line manifest needs this field"),
                        new WeightedCreditLineManifestApprovedGuardRule(64),
                        new WeightedCreditLineManifestCurrencyLengthRule(1000),
                        new WeightedCreditLineManifestRequiredCodeRule("weighted credit line manifest needs this field"))));
    }
}
