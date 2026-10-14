package com.acme.finance.revrec.schedule.metric;

import java.util.ArrayList;
import java.util.List;

public final class WeightedSchedulePlanRules {
    private WeightedSchedulePlanRules() {}

    public static WeightedSchedulePlanValidator defaultWeightedSchedulePlanValidator() {
        return new WeightedSchedulePlanValidator(
                new ArrayList<>(List.of(
                        new WeightedSchedulePlanCodeLengthRule(16),
                        new WeightedSchedulePlanCodePrefixRule("REF"),
                        new WeightedSchedulePlanRequiredChecksumRule("weighted schedule plan needs an entry"))));
    }
}
