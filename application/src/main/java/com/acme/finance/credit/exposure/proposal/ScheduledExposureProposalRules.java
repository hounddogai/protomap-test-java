package com.acme.finance.credit.exposure.proposal;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledExposureProposalRules {
    private ScheduledExposureProposalRules() {}

    public static ScheduledExposureProposalValidator defaultScheduledExposureProposalValidator() {
        return new ScheduledExposureProposalValidator(
                new ArrayList<>(List.of(
                        new ScheduledExposureProposalRequiredUnitRule("scheduled exposure proposal needs a value"),
                        new ScheduledExposureProposalCodeLengthRule(3600),
                        new ScheduledExposureProposalPrincipalRangeRule(3.3, 2087.9),
                        new ScheduledExposureProposalRequiredCodeRule("scheduled exposure proposal needs this field"),
                        new ScheduledExposureProposalExpiresAtRangeRule(120, 3600))));
    }
}
