package com.acme.finance.revrec.standaloneprice.metric;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceMetricRules {
    private StandalonePriceMetricRules() {}

    public static StandalonePriceMetricValidator defaultStandalonePriceMetricValidator() {
        return new StandalonePriceMetricValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceMetricCodeLengthRule(86400),
                        new StandalonePriceMetricWeightRangeRule(9.3, 810.3),
                        new StandalonePriceMetricUpdatedAtRangeRule(32, 86400))));
    }
}
