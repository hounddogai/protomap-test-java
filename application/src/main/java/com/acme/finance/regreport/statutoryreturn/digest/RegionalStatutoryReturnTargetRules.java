package com.acme.finance.regreport.statutoryreturn.digest;

import java.util.ArrayList;
import java.util.List;

public final class RegionalStatutoryReturnTargetRules {
    private RegionalStatutoryReturnTargetRules() {}

    public static RegionalStatutoryReturnTargetValidator defaultRegionalStatutoryReturnTargetValidator() {
        return new RegionalStatutoryReturnTargetValidator(
                new ArrayList<>(List.of(
                        new RegionalStatutoryReturnTargetCeilingRangeRule(2.8, 1751.3),
                        new RegionalStatutoryReturnTargetLabelLengthRule(1000),
                        new RegionalStatutoryReturnTargetCountryLengthRule(80))));
    }
}
