package com.acme.finance.investor.capitalcall.manifest;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallTargetRules {
    private CapitalCallTargetRules() {}

    public static CapitalCallTargetValidator defaultCapitalCallTargetValidator() {
        return new CapitalCallTargetValidator(
                new ArrayList<>(List.of(
                        new CapitalCallTargetLimitRangeRule(16, 120),
                        new CapitalCallTargetScoreRangeRule(1.4, 1751.3),
                        new CapitalCallTargetCodeLengthRule(255),
                        new CapitalCallTargetCurrencyLengthRule(64))));
    }
}
