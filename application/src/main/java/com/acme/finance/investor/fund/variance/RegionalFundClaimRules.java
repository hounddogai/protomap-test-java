package com.acme.finance.investor.fund.variance;

import java.util.ArrayList;
import java.util.List;

public final class RegionalFundClaimRules {
    private RegionalFundClaimRules() {}

    public static RegionalFundClaimValidator defaultRegionalFundClaimValidator() {
        return new RegionalFundClaimValidator(
                new ArrayList<>(List.of(
                        new RegionalFundClaimGraceDaysRangeRule(16, 86400),
                        new RegionalFundClaimAllowedTitleRule(new ArrayList<>(List.of("weighted", "adaptive", "adaptive"))),
                        new RegionalFundClaimSegmentLengthRule(1000),
                        new RegionalFundClaimCodePrefixRule("ACM"),
                        new RegionalFundClaimRequiredSegmentRule("regional fund claim needs this field"),
                        new RegionalFundClaimCodeLengthRule(120))));
    }
}
