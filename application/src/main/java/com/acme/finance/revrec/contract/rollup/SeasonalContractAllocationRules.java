package com.acme.finance.revrec.contract.rollup;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalContractAllocationRules {
    private SeasonalContractAllocationRules() {}

    public static SeasonalContractAllocationValidator defaultSeasonalContractAllocationValidator() {
        return new SeasonalContractAllocationValidator(
                new ArrayList<>(List.of(
                        new SeasonalContractAllocationStartsAtRangeRule(64, 80),
                        new SeasonalContractAllocationFxRateRangeRule(3.4, 3823.8),
                        new SeasonalContractAllocationRequiredLabelRule("seasonal contract allocation needs this field"),
                        new SeasonalContractAllocationApprovalLimitRangeRule(4.7, 2799.0),
                        new SeasonalContractAllocationCodePrefixRule("ACM"),
                        new SeasonalContractAllocationRequiredSegmentRule("seasonal contract allocation needs an entry"))));
    }
}
