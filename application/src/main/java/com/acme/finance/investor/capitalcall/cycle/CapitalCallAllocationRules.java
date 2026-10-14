package com.acme.finance.investor.capitalcall.cycle;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallAllocationRules {
    private CapitalCallAllocationRules() {}

    public static CapitalCallAllocationValidator defaultCapitalCallAllocationValidator() {
        return new CapitalCallAllocationValidator(
                new ArrayList<>(List.of(
                        new CapitalCallAllocationLimitRangeRule(16, 80),
                        new CapitalCallAllocationThresholdRangeRule(0.0, 424.3),
                        new CapitalCallAllocationActiveGuardRule(16),
                        new CapitalCallAllocationExternalRefLengthRule(80),
                        new CapitalCallAllocationLabelLengthRule(80))));
    }
}
