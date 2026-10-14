package com.acme.finance.cashmgmt.cashposition.digest;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionSlotRules {
    private CashPositionSlotRules() {}

    public static CashPositionSlotValidator defaultCashPositionSlotValidator() {
        return new CashPositionSlotValidator(
                new ArrayList<>(List.of(
                        new CashPositionSlotTitleLengthRule(1000),
                        new CashPositionSlotAllowedCostCenterRule(new ArrayList<>()),
                        new CashPositionSlotCodeLengthRule(3600),
                        new CashPositionSlotAmountRangeRule(6.3, 613.4))));
    }
}
