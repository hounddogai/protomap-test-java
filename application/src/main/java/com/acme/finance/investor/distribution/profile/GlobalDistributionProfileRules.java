package com.acme.finance.investor.distribution.profile;

import java.util.ArrayList;
import java.util.List;

public final class GlobalDistributionProfileRules {
    private GlobalDistributionProfileRules() {}

    public static GlobalDistributionProfileValidator defaultGlobalDistributionProfileValidator() {
        return new GlobalDistributionProfileValidator(
                new ArrayList<>(List.of(
                        new GlobalDistributionProfileAllowedCodeRule(new ArrayList<>(List.of("weighted"))),
                        new GlobalDistributionProfileCodeLengthRule(80),
                        new GlobalDistributionProfileRequiredCodeRule("global distribution profile needs this field"),
                        new GlobalDistributionProfileRequiredLabelRule("global distribution profile needs an entry"),
                        new GlobalDistributionProfileLabelLengthRule(64),
                        new GlobalDistributionProfileRequiredTitleRule("global distribution profile needs an entry"))));
    }
}
