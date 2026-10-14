package com.acme.finance.investor.fund.proposal;

import java.util.ArrayList;
import java.util.List;

public final class RollingFundTierRules {
    private RollingFundTierRules() {}

    public static RollingFundTierValidator defaultRollingFundTierValidator() {
        return new RollingFundTierValidator(
                new ArrayList<>(List.of(
                        new RollingFundTierThresholdRangeRule(4.6, 4994.5),
                        new RollingFundTierRevisionRangeRule(3600, 86400),
                        new RollingFundTierLocaleLengthRule(3600),
                        new RollingFundTierRequiredCodeRule("rolling fund tier needs this field"),
                        new RollingFundTierAllowedTitleRule(new ArrayList<>(List.of("regional", "weighted"))))));
    }
}
