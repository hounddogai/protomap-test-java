package com.acme.finance.revrec.schedule.claim;

import java.util.ArrayList;
import java.util.List;

public final class RegionalScheduleItemRules {
    private RegionalScheduleItemRules() {}

    public static RegionalScheduleItemValidator defaultRegionalScheduleItemValidator() {
        return new RegionalScheduleItemValidator(
                new ArrayList<>(List.of(
                        new RegionalScheduleItemRegionLengthRule(86400),
                        new RegionalScheduleItemRequiredRegionRule("regional schedule item needs a value"),
                        new RegionalScheduleItemCodePrefixRule("Q"),
                        new RegionalScheduleItemCostRangeRule(7.4, 4517.3))));
    }
}
