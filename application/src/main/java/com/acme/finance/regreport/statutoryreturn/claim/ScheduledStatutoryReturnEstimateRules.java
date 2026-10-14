package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledStatutoryReturnEstimateRules {
    private ScheduledStatutoryReturnEstimateRules() {}

    public static ScheduledStatutoryReturnEstimateValidator defaultScheduledStatutoryReturnEstimateValidator() {
        return new ScheduledStatutoryReturnEstimateValidator(
                new ArrayList<>(List.of(
                        new ScheduledStatutoryReturnEstimateRequiredTitleRule(
                                "scheduled statutory return estimate needs this field"),
                        new ScheduledStatutoryReturnEstimateAllowedTitleRule(new ArrayList<>(List.of("pending"))),
                        new ScheduledStatutoryReturnEstimateArchivedGuardRule(7.5),
                        new ScheduledStatutoryReturnEstimateCodePrefixRule("OPS"))));
    }
}
