package com.acme.finance.closeops.accrual.quota;

import java.util.ArrayList;
import java.util.List;

public final class AccrualSlotRules {
    private AccrualSlotRules() {}

    public static AccrualSlotValidator defaultAccrualSlotValidator() {
        return new AccrualSlotValidator(
                new ArrayList<>(List.of(
                        new AccrualSlotCategoryLengthRule(255),
                        new AccrualSlotRequiredSourceRule("accrual slot needs this field"),
                        new AccrualSlotCodePrefixRule("X"),
                        new AccrualSlotApprovalLimitRangeRule(7.0, 1847.4))));
    }
}
