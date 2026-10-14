package com.acme.finance.spendctl.spendlimit.window;

import java.util.ArrayList;
import java.util.List;

public final class SpendLimitProposalRules {
    private SpendLimitProposalRules() {}

    public static SpendLimitProposalValidator defaultSpendLimitProposalValidator() {
        return new SpendLimitProposalValidator(
                new ArrayList<>(List.of(
                        new SpendLimitProposalRequiredCategoryRule("spend limit proposal needs an entry"),
                        new SpendLimitProposalBatchSizeRangeRule(64, 86400),
                        new SpendLimitProposalWeightRangeRule(1.2, 1409.1),
                        new SpendLimitProposalRequiredRegionRule("spend limit proposal needs a value"),
                        new SpendLimitProposalRegionLengthRule(64))));
    }
}
