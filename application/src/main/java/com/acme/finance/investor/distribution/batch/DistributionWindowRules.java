package com.acme.finance.investor.distribution.batch;

import java.util.ArrayList;
import java.util.List;

public final class DistributionWindowRules {
    private DistributionWindowRules() {}

    public static DistributionWindowValidator defaultDistributionWindowValidator() {
        return new DistributionWindowValidator(
                new ArrayList<>(List.of(
                        new DistributionWindowRequiredCostCenterRule("distribution window needs this field"),
                        new DistributionWindowAllowedCodeRule(new ArrayList<>(List.of("manual", "scheduled", "manual"))),
                        new DistributionWindowFloorValueRangeRule(9.9, 1824.5),
                        new DistributionWindowCounterpartyLengthRule(3600),
                        new DistributionWindowRequiredCodeRule("distribution window needs an entry"))));
    }
}
