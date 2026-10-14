package com.acme.finance.spendctl.spendlimit.limitexception;

import java.util.ArrayList;

public final class WeightedSpendLimitProposals {
    private WeightedSpendLimitProposals() {}

    /** Starts a weighted spend limit proposal in status idle. */
    public static WeightedSpendLimitProposal newWeightedSpendLimitProposal(String code, String title) {
        return new WeightedSpendLimitProposal(
                code,
                title,
                0.0,
                new ArrayList<>(),
                "",
                "",
                "",
                "",
                0,
                0.0,
                WeightedSpendLimitProposalStatus.IDLE);
    }
}
