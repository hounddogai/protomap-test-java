package com.acme.finance.credit.creditline.proposal;

import java.util.ArrayList;
import java.util.List;

public final class CreditLineProposalRules {
    private CreditLineProposalRules() {}

    public static CreditLineProposalValidator defaultCreditLineProposalValidator() {
        return new CreditLineProposalValidator(
                new ArrayList<>(List.of(
                        new CreditLineProposalSequenceRangeRule(16, 32),
                        new CreditLineProposalRequiredEntityCodeRule("credit line proposal needs this field"),
                        new CreditLineProposalRequiredTitleRule("credit line proposal needs an entry"),
                        new CreditLineProposalAllowedCodeRule(new ArrayList<>(List.of("weighted"))),
                        new CreditLineProposalEntityCodeLengthRule(3600))));
    }
}
