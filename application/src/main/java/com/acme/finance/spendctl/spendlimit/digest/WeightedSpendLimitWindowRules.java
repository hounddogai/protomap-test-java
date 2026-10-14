package com.acme.finance.spendctl.spendlimit.digest;

import java.util.ArrayList;
import java.util.List;

public final class WeightedSpendLimitWindowRules {
    private WeightedSpendLimitWindowRules() {}

    public static WeightedSpendLimitWindowValidator defaultWeightedSpendLimitWindowValidator() {
        return new WeightedSpendLimitWindowValidator(
                new ArrayList<>(List.of(
                        new WeightedSpendLimitWindowRequiredLedgerCodeRule("weighted spend limit window needs this field"),
                        new WeightedSpendLimitWindowAllowedLabelRule(new ArrayList<>(List.of("manual", "batched"))),
                        new WeightedSpendLimitWindowRequiredCodeRule("weighted spend limit window needs a value"),
                        new WeightedSpendLimitWindowLedgerCodeLengthRule(64),
                        new WeightedSpendLimitWindowCodePrefixRule("OPS"))));
    }
}
