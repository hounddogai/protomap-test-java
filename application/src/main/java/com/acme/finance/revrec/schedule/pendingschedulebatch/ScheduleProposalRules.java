package com.acme.finance.revrec.schedule.pendingschedulebatch;

import java.util.ArrayList;
import java.util.List;

public final class ScheduleProposalRules {
    private ScheduleProposalRules() {}

    public static ScheduleProposalValidator defaultScheduleProposalValidator() {
        return new ScheduleProposalValidator(
                new ArrayList<>(List.of(
                        new ScheduleProposalCodePrefixRule("X"),
                        new ScheduleProposalTaxRateRangeRule(5.5, 3074.2),
                        new ScheduleProposalGraceDaysRangeRule(80, 86400),
                        new ScheduleProposalVersionRangeRule(32, 86400),
                        new ScheduleProposalCodeLengthRule(64))));
    }
}
