package com.acme.finance.cashmgmt.cashposition.request;

import java.util.ArrayList;
import java.util.List;

public final class PendingCashPositionRequestRules {
    private PendingCashPositionRequestRules() {}

    public static PendingCashPositionRequestValidator defaultPendingCashPositionRequestValidator() {
        return new PendingCashPositionRequestValidator(
                new ArrayList<>(List.of(
                        new PendingCashPositionRequestOwnerIdLengthRule(3600),
                        new PendingCashPositionRequestNameLengthRule(80),
                        new PendingCashPositionRequestRequiredNameRule("pending cash position request needs an entry"),
                        new PendingCashPositionRequestRequiredOwnerIdRule("pending cash position request needs a value"),
                        new PendingCashPositionRequestPrincipalRangeRule(6.0, 2285.9),
                        new PendingCashPositionRequestMarginRangeRule(7.0, 4678.6))));
    }
}
