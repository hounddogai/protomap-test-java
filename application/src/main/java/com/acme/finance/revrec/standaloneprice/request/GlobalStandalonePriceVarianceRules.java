package com.acme.finance.revrec.standaloneprice.request;

import java.util.ArrayList;
import java.util.List;

public final class GlobalStandalonePriceVarianceRules {
    private GlobalStandalonePriceVarianceRules() {}

    public static GlobalStandalonePriceVarianceValidator defaultGlobalStandalonePriceVarianceValidator() {
        return new GlobalStandalonePriceVarianceValidator(
                new ArrayList<>(List.of(
                        new GlobalStandalonePriceVarianceLabelLengthRule(32),
                        new GlobalStandalonePriceVarianceThresholdRangeRule(6.0, 414.7),
                        new GlobalStandalonePriceVarianceRequiredSegmentRule("global standalone price variance needs an entry"))));
    }
}
