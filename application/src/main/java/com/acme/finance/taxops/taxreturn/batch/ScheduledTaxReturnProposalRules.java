package com.acme.finance.taxops.taxreturn.batch;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledTaxReturnProposalRules {
    private ScheduledTaxReturnProposalRules() {}

    public static ScheduledTaxReturnProposalValidator defaultScheduledTaxReturnProposalValidator() {
        return new ScheduledTaxReturnProposalValidator(
                new ArrayList<>(List.of(
                        new ScheduledTaxReturnProposalMaximumRangeRule(3.1, 2448.5),
                        new ScheduledTaxReturnProposalTitleLengthRule(255),
                        new ScheduledTaxReturnProposalCodeLengthRule(16),
                        new ScheduledTaxReturnProposalAllowedTitleRule(new ArrayList<>(List.of("batched"))))));
    }
}
