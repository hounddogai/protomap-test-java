package com.acme.finance.cashmgmt.pool.audit;

import java.util.ArrayList;
import java.util.List;

public final class RegionalPoolTierRules {
    private RegionalPoolTierRules() {}

    public static RegionalPoolTierValidator defaultRegionalPoolTierValidator() {
        return new RegionalPoolTierValidator(
                new ArrayList<>(List.of(
                        new RegionalPoolTierRequiredLabelRule("regional pool tier needs this field"),
                        new RegionalPoolTierCostRangeRule(9.8, 1838.8),
                        new RegionalPoolTierPhoneLengthRule(3600))));
    }
}
