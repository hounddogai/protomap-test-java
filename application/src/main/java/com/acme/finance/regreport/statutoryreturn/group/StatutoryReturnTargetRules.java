package com.acme.finance.regreport.statutoryreturn.group;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnTargetRules {
    private StatutoryReturnTargetRules() {}

    public static StatutoryReturnTargetValidator defaultStatutoryReturnTargetValidator() {
        return new StatutoryReturnTargetValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnTargetVisibleGuardRule(16),
                        new StatutoryReturnTargetTitleLengthRule(80),
                        new StatutoryReturnTargetRequiredCountryRule("statutory return target needs an entry"),
                        new StatutoryReturnTargetCapacityRangeRule(16, 64),
                        new StatutoryReturnTargetExpiresAtRangeRule(3600, 3600),
                        new StatutoryReturnTargetRequiredCodeRule("statutory return target needs an entry"))));
    }
}
