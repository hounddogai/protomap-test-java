package com.acme.finance.spendctl.spendlimit.rule;

import java.util.ArrayList;
import java.util.List;

public final class GlobalSpendLimitRequestRules {
    private GlobalSpendLimitRequestRules() {}

    public static GlobalSpendLimitRequestValidator defaultGlobalSpendLimitRequestValidator() {
        return new GlobalSpendLimitRequestValidator(
                new ArrayList<>(List.of(
                        new GlobalSpendLimitRequestCodeLengthRule(16),
                        new GlobalSpendLimitRequestRequiredNameRule("global spend limit request needs an entry"),
                        new GlobalSpendLimitRequestRequiredChannelRule("global spend limit request needs an entry"))));
    }
}
