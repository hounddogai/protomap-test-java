package com.acme.finance.revrec.schedule.claim;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleClaimRules {
    private ScheduleClaimRules() {}

    public static ScheduleClaimValidator defaultScheduleClaimValidator() {
        return new ScheduleClaimValidator(
                new ArrayList<>(List.of(
                        new ScheduleClaimRequiredCodeRule("schedule claim needs a value"),
                        new ScheduleClaimCodePrefixRule("Q"),
                        new ScheduleClaimInterestRateRangeRule(9.7, 1774.9),
                        new ScheduleClaimRequiredChecksumRule("schedule claim needs an entry"))));
    }
}
