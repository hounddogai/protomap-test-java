package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnProfileRules {
    private StatutoryReturnProfileRules() {}

    public static StatutoryReturnProfileValidator defaultStatutoryReturnProfileValidator() {
        return new StatutoryReturnProfileValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnProfileLocaleLengthRule(64),
                        new StatutoryReturnProfileRequiredCodeRule("statutory return profile needs an entry"),
                        new StatutoryReturnProfilePrincipalRangeRule(2.5, 863.0),
                        new StatutoryReturnProfileRequiredLocaleRule("statutory return profile needs this field"))));
    }
}
