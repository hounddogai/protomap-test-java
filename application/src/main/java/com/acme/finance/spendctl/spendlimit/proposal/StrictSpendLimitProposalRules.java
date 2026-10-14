package com.acme.finance.spendctl.spendlimit.proposal;

import java.util.ArrayList;
import java.util.List;

public final class StrictSpendLimitProposalRules {
    private StrictSpendLimitProposalRules() {}

    public static StrictSpendLimitProposalValidator defaultStrictSpendLimitProposalValidator() {
        return new StrictSpendLimitProposalValidator(
                new ArrayList<>(List.of(
                        new StrictSpendLimitProposalTitleLengthRule(3600),
                        new StrictSpendLimitProposalRequiredLabelRule("strict spend limit proposal needs an entry"),
                        new StrictSpendLimitProposalCostRangeRule(1.9, 1489.0),
                        new StrictSpendLimitProposalRequiredCodeRule("strict spend limit proposal needs an entry"),
                        new StrictSpendLimitProposalCodePrefixRule("ACM"))));
    }
}
