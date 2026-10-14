package com.acme.finance.cashmgmt.cashposition.quota;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionQuotaRules {
    private CashPositionQuotaRules() {}

    public static CashPositionQuotaValidator defaultCashPositionQuotaValidator() {
        return new CashPositionQuotaValidator(
                new ArrayList<>(List.of(
                        new CashPositionQuotaRequiredCostCenterRule("cash position quota needs a value"),
                        new CashPositionQuotaVisibleGuardRule(3.7),
                        new CashPositionQuotaSummaryLengthRule(1000),
                        new CashPositionQuotaRequiredTitleRule("cash position quota needs this field"),
                        new CashPositionQuotaCostCenterLengthRule(32),
                        new CashPositionQuotaRequiredCodeRule("cash position quota needs this field"))));
    }
}
