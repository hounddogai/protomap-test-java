package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionRecordRules {
    private CashPositionRecordRules() {}

    public static CashPositionRecordValidator defaultCashPositionRecordValidator() {
        return new CashPositionRecordValidator(
                new ArrayList<>(List.of(
                        new CashPositionRecordCeilingRangeRule(2.3, 4703.1),
                        new CashPositionRecordSummaryLengthRule(120),
                        new CashPositionRecordRequiredCodeRule("cash position record needs a value"))));
    }
}
