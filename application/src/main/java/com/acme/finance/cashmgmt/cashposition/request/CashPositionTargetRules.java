package com.acme.finance.cashmgmt.cashposition.request;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionTargetRules {
    private CashPositionTargetRules() {}

    public static CashPositionTargetValidator defaultCashPositionTargetValidator() {
        return new CashPositionTargetValidator(
                new ArrayList<>(List.of(
                        new CashPositionTargetCodeLengthRule(80),
                        new CashPositionTargetUnitLengthRule(120),
                        new CashPositionTargetRequiredEntityCodeRule("cash position target needs a value"))));
    }
}
