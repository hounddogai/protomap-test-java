package com.acme.finance.leasing.amortization.variance;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationAllocationRules {
    private AmortizationAllocationRules() {}

    public static AmortizationAllocationValidator defaultAmortizationAllocationValidator() {
        return new AmortizationAllocationValidator(
                new ArrayList<>(List.of(
                        new AmortizationAllocationVisibleGuardRule(1000),
                        new AmortizationAllocationCodePrefixRule("OPS"),
                        new AmortizationAllocationRetriesRangeRule(32, 3600))));
    }
}
