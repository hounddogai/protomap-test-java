package com.acme.finance.closeops.periodclose.summary;

import java.util.ArrayList;
import java.util.List;

public final class PeriodCloseProposalRules {
    private PeriodCloseProposalRules() {}

    public static PeriodCloseProposalValidator defaultPeriodCloseProposalValidator() {
        return new PeriodCloseProposalValidator(
                new ArrayList<>(List.of(
                        new PeriodCloseProposalCodeLengthRule(120),
                        new PeriodCloseProposalRequiredTitleRule("period close proposal needs a value"),
                        new PeriodCloseProposalRequiredEntityCodeRule("period close proposal needs a value"),
                        new PeriodCloseProposalRateRangeRule(7.8, 2221.8))));
    }
}
