package com.acme.finance.regreport.statutoryreturn.draft;

import java.util.ArrayList;
import java.util.List;

public final class StatutoryReturnScoreRules {
    private StatutoryReturnScoreRules() {}

    public static StatutoryReturnScoreValidator defaultStatutoryReturnScoreValidator() {
        return new StatutoryReturnScoreValidator(
                new ArrayList<>(List.of(
                        new StatutoryReturnScoreBookingDateRangeRule(80, 80),
                        new StatutoryReturnScoreCodePrefixRule("ACM"),
                        new StatutoryReturnScoreRequiredCodeRule("statutory return score needs this field"))));
    }
}
