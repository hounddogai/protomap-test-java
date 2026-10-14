package com.acme.finance.fpna.driver.tier;

import java.util.ArrayList;
import java.util.List;

public final class WeightedDriverTierRules {
    private WeightedDriverTierRules() {}

    public static WeightedDriverTierValidator defaultWeightedDriverTierValidator() {
        return new WeightedDriverTierValidator(
                new ArrayList<>(List.of(
                        new WeightedDriverTierTitleLengthRule(1000),
                        new WeightedDriverTierCodeLengthRule(1000),
                        new WeightedDriverTierChecksumLengthRule(1000))));
    }
}
