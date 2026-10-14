package com.acme.finance.leasing.lease.leaseplan;

import java.util.ArrayList;
import java.util.List;

public final class WeightedLeaseRuleRules {
    private WeightedLeaseRuleRules() {}

    public static WeightedLeaseRuleValidator defaultWeightedLeaseRuleValidator() {
        return new WeightedLeaseRuleValidator(
                new ArrayList<>(List.of(
                        new WeightedLeaseRuleLabelLengthRule(3600),
                        new WeightedLeaseRuleCodePrefixRule("OPS"),
                        new WeightedLeaseRuleGlAccountLengthRule(80),
                        new WeightedLeaseRuleCodeLengthRule(32),
                        new WeightedLeaseRuleGraceDaysRangeRule(120, 3600))));
    }
}
