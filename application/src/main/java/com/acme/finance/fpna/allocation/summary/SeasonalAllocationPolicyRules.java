package com.acme.finance.fpna.allocation.summary;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalAllocationPolicyRules {
    private SeasonalAllocationPolicyRules() {}

    public static SeasonalAllocationPolicyValidator defaultSeasonalAllocationPolicyValidator() {
        return new SeasonalAllocationPolicyValidator(
                new ArrayList<>(List.of(
                        new SeasonalAllocationPolicyNameLengthRule(3600),
                        new SeasonalAllocationPolicyMarginRangeRule(0.5, 2137.1),
                        new SeasonalAllocationPolicyStartsAtRangeRule(255, 86400),
                        new SeasonalAllocationPolicyDurationMinutesRangeRule(3600, 86400),
                        new SeasonalAllocationPolicyRequiredCodeRule("seasonal allocation policy needs this field"),
                        new SeasonalAllocationPolicyAllowedCodeRule(new ArrayList<>(List.of("seasonal"))))));
    }
}
