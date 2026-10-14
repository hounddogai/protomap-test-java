package com.acme.finance.closeops.accrual.assignment;

import java.util.ArrayList;
import java.util.List;

public final class AccrualRecordRules {
    private AccrualRecordRules() {}

    public static AccrualRecordValidator defaultAccrualRecordValidator() {
        return new AccrualRecordValidator(
                new ArrayList<>(List.of(
                        new AccrualRecordApprovalLimitRangeRule(0.3, 4842.3),
                        new AccrualRecordTitleLengthRule(80),
                        new AccrualRecordRequiredCodeRule("accrual record needs an entry"),
                        new AccrualRecordRequiredTitleRule("accrual record needs this field"))));
    }
}
