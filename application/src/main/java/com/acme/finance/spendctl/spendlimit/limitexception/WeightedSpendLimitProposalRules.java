package com.acme.finance.spendctl.spendlimit.limitexception;

import java.util.ArrayList;
import java.util.List;

public final class WeightedSpendLimitProposalRules {
    private WeightedSpendLimitProposalRules() {}

    public static WeightedSpendLimitProposalValidator defaultWeightedSpendLimitProposalValidator() {
        return new WeightedSpendLimitProposalValidator(
                new ArrayList<>(List.of(
                        new WeightedSpendLimitProposalDurationMinutesRangeRule(32, 32),
                        new WeightedSpendLimitProposalTagsLimitRule(3600, new ArrayList<>()),
                        new WeightedSpendLimitProposalCodePrefixRule("Q"),
                        new WeightedSpendLimitProposalCounterpartyLengthRule(16),
                        new WeightedSpendLimitProposalAllowedSourceRule(
                                new ArrayList<>(List.of("scheduled", "scheduled", "manual"))),
                        new WeightedSpendLimitProposalLedgerCodeLengthRule(80))));
    }
}
