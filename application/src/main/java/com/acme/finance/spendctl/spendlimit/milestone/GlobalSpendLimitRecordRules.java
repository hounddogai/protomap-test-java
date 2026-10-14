package com.acme.finance.spendctl.spendlimit.milestone;

import java.util.ArrayList;
import java.util.List;

public final class GlobalSpendLimitRecordRules {
    private GlobalSpendLimitRecordRules() {}

    public static GlobalSpendLimitRecordValidator defaultGlobalSpendLimitRecordValidator() {
        return new GlobalSpendLimitRecordValidator(
                new ArrayList<>(List.of(
                        new GlobalSpendLimitRecordRequiredCountryRule("global spend limit record needs an entry"),
                        new GlobalSpendLimitRecordBudgetRangeRule(8.2, 487.6),
                        new GlobalSpendLimitRecordLabelLengthRule(64),
                        new GlobalSpendLimitRecordRequiredLabelRule("global spend limit record needs an entry"),
                        new GlobalSpendLimitRecordCodePrefixRule("OPS"))));
    }
}
