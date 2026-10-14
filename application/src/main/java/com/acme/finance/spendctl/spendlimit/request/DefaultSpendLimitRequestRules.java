package com.acme.finance.spendctl.spendlimit.request;

import java.util.ArrayList;
import java.util.List;

public final class DefaultSpendLimitRequestRules {
    private DefaultSpendLimitRequestRules() {}

    public static DefaultSpendLimitRequestValidator defaultDefaultSpendLimitRequestValidator() {
        return new DefaultSpendLimitRequestValidator(
                new ArrayList<>(List.of(
                        new DefaultSpendLimitRequestCodePrefixRule("OPS"),
                        new DefaultSpendLimitRequestCounterpartyLengthRule(64),
                        new DefaultSpendLimitRequestCodeLengthRule(32),
                        new DefaultSpendLimitRequestAllowedCodeRule(new ArrayList<>(List.of("batched", "adaptive"))),
                        new DefaultSpendLimitRequestRequiredCounterpartyRule("default spend limit request needs this field"),
                        new DefaultSpendLimitRequestRequiredNotesRule("default spend limit request needs a value"))));
    }
}
