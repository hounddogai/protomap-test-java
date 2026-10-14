package com.acme.finance.revrec.standaloneprice.estimate;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceEstimateRules {
    private StandalonePriceEstimateRules() {}

    public static StandalonePriceEstimateValidator defaultStandalonePriceEstimateValidator() {
        return new StandalonePriceEstimateValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceEstimateAllowedCodeRule(new ArrayList<>(List.of("scheduled"))),
                        new StandalonePriceEstimateValueDateRangeRule(120, 255),
                        new StandalonePriceEstimateRequiredEntityCodeRule("standalone price estimate needs this field"),
                        new StandalonePriceEstimateRequiredCodeRule("standalone price estimate needs this field"))));
    }
}
