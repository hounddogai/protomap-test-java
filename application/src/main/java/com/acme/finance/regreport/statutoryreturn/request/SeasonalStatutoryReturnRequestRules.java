package com.acme.finance.regreport.statutoryreturn.request;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalStatutoryReturnRequestRules {
    private SeasonalStatutoryReturnRequestRules() {}

    public static SeasonalStatutoryReturnRequestValidator defaultSeasonalStatutoryReturnRequestValidator() {
        return new SeasonalStatutoryReturnRequestValidator(
                new ArrayList<>(List.of(
                        new SeasonalStatutoryReturnRequestAllowedEntityCodeRule(
                                new ArrayList<>(List.of("global", "fallback", "scheduled"))),
                        new SeasonalStatutoryReturnRequestTenorDaysRangeRule(120, 3600),
                        new SeasonalStatutoryReturnRequestRequiredTitleRule(
                                "seasonal statutory return request needs this field"),
                        new SeasonalStatutoryReturnRequestFloorValueRangeRule(5.8, 4952.5),
                        new SeasonalStatutoryReturnRequestTitleLengthRule(16),
                        new SeasonalStatutoryReturnRequestActiveGuardRule(2.6))));
    }
}
