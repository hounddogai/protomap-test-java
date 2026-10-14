package com.acme.finance.cashmgmt.cashposition.digest;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionDigestRules {
    private CashPositionDigestRules() {}

    public static CashPositionDigestValidator defaultCashPositionDigestValidator() {
        return new CashPositionDigestValidator(
                new ArrayList<>(List.of(
                        new CashPositionDigestAllowedSummaryRule(new ArrayList<>()),
                        new CashPositionDigestRequiredGlAccountRule("cash position digest needs an entry"),
                        new CashPositionDigestRequiredTitleRule("cash position digest needs this field"),
                        new CashPositionDigestCodeLengthRule(1000),
                        new CashPositionDigestSummaryLengthRule(16))));
    }
}
