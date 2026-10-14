package com.acme.finance.leasing.renewal.window;

import java.util.ArrayList;
import java.util.List;

public final class RenewalProposalRules {
    private RenewalProposalRules() {}

    public static RenewalProposalValidator defaultRenewalProposalValidator() {
        return new RenewalProposalValidator(
                new ArrayList<>(List.of(
                        new RenewalProposalCodePrefixRule("Q"),
                        new RenewalProposalLabelLengthRule(3600),
                        new RenewalProposalCodeLengthRule(120),
                        new RenewalProposalDiscountRangeRule(1.7, 4945.6),
                        new RenewalProposalExpiresAtRangeRule(32, 86400))));
    }
}
