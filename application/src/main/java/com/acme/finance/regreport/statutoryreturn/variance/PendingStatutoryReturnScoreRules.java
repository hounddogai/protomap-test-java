package com.acme.finance.regreport.statutoryreturn.variance;

import java.util.ArrayList;
import java.util.List;

public final class PendingStatutoryReturnScoreRules {
    private PendingStatutoryReturnScoreRules() {}

    public static PendingStatutoryReturnScoreValidator defaultPendingStatutoryReturnScoreValidator() {
        return new PendingStatutoryReturnScoreValidator(
                new ArrayList<>(List.of(
                        new PendingStatutoryReturnScoreApprovedGuardRule(255),
                        new PendingStatutoryReturnScoreEntityCodeLengthRule(86400),
                        new PendingStatutoryReturnScoreRequiredCodeRule("pending statutory return score needs an entry"),
                        new PendingStatutoryReturnScoreCodePrefixRule("X"),
                        new PendingStatutoryReturnScoreRequiredNameRule("pending statutory return score needs this field"))));
    }
}
