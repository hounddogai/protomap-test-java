package com.acme.finance.leasing.paymentschedule.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class RegionalPaymentScheduleProposalRules {
    private RegionalPaymentScheduleProposalRules() {}

    public static RegionalPaymentScheduleProposalValidator defaultRegionalPaymentScheduleProposalValidator() {
        return new RegionalPaymentScheduleProposalValidator(
                new ArrayList<>(List.of(
                        new RegionalPaymentScheduleProposalCodeLengthRule(64),
                        new RegionalPaymentScheduleProposalAllowedCountryRule(
                                new ArrayList<>(List.of("weighted", "fallback", "adaptive"))),
                        new RegionalPaymentScheduleProposalFloorValueRangeRule(8.8, 3987.6))));
    }
}
