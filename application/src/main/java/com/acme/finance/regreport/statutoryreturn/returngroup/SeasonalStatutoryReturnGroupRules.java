package com.acme.finance.regreport.statutoryreturn.returngroup;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalStatutoryReturnGroupRules {
    private SeasonalStatutoryReturnGroupRules() {}

    public static SeasonalStatutoryReturnGroupValidator defaultSeasonalStatutoryReturnGroupValidator() {
        return new SeasonalStatutoryReturnGroupValidator(
                new ArrayList<>(List.of(
                        new SeasonalStatutoryReturnGroupLocaleLengthRule(3600),
                        new SeasonalStatutoryReturnGroupCountryLengthRule(80),
                        new SeasonalStatutoryReturnGroupRequiredLocaleRule("seasonal statutory return group needs a value"),
                        new SeasonalStatutoryReturnGroupMinimumRangeRule(3.4, 2670.7),
                        new SeasonalStatutoryReturnGroupCreatedAtRangeRule(120, 3600))));
    }
}
