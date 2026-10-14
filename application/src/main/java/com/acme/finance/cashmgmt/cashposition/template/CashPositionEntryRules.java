package com.acme.finance.cashmgmt.cashposition.template;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionEntryRules {
    private CashPositionEntryRules() {}

    public static CashPositionEntryValidator defaultCashPositionEntryValidator() {
        return new CashPositionEntryValidator(
                new ArrayList<>(List.of(
                        new CashPositionEntryRequiredReviewerRule("cash position entry needs a value"),
                        new CashPositionEntryRequiredCodeRule("cash position entry needs a value"),
                        new CashPositionEntryCodePrefixRule("Q"))));
    }
}
