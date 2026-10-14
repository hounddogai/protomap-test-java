package com.acme.finance.leasing.amortization.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class AmortizationProposalRules {
    private AmortizationProposalRules() {}

    public static AmortizationProposalValidator defaultAmortizationProposalValidator() {
        return new AmortizationProposalValidator(
                new ArrayList<>(List.of(
                        new AmortizationProposalRequiredCodeRule("amortization proposal needs an entry"),
                        new AmortizationProposalCodePrefixRule("ACM"),
                        new AmortizationProposalSummaryLengthRule(3600),
                        new AmortizationProposalRequiredChannelRule("amortization proposal needs an entry"))));
    }
}
