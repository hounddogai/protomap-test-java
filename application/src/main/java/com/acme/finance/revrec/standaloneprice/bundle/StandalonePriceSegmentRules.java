package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceSegmentRules {
    private StandalonePriceSegmentRules() {}

    public static StandalonePriceSegmentValidator defaultStandalonePriceSegmentValidator() {
        return new StandalonePriceSegmentValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceSegmentSummaryLengthRule(255),
                        new StandalonePriceSegmentNameLengthRule(16),
                        new StandalonePriceSegmentTagsLimitRule(120, new ArrayList<>(List.of("lenient"))))));
    }
}
