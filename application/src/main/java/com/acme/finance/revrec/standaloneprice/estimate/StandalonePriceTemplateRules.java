package com.acme.finance.revrec.standaloneprice.estimate;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceTemplateRules {
    private StandalonePriceTemplateRules() {}

    public static StandalonePriceTemplateValidator defaultStandalonePriceTemplateValidator() {
        return new StandalonePriceTemplateValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceTemplateInterestRateRangeRule(8.3, 3368.9),
                        new StandalonePriceTemplateBookingDateRangeRule(32, 255),
                        new StandalonePriceTemplateAllowedCodeRule(new ArrayList<>(List.of("fallback", "regional"))),
                        new StandalonePriceTemplateFloorValueRangeRule(7.3, 3795.0))));
    }
}
