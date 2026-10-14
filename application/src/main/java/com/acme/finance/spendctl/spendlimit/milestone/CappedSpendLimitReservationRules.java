package com.acme.finance.spendctl.spendlimit.milestone;

import java.util.ArrayList;
import java.util.List;

public final class CappedSpendLimitReservationRules {
    private CappedSpendLimitReservationRules() {}

    public static CappedSpendLimitReservationValidator defaultCappedSpendLimitReservationValidator() {
        return new CappedSpendLimitReservationValidator(
                new ArrayList<>(List.of(
                        new CappedSpendLimitReservationAllowedLedgerCodeRule(new ArrayList<>(List.of("global", "weighted"))),
                        new CappedSpendLimitReservationTitleLengthRule(32),
                        new CappedSpendLimitReservationRequiredRegionRule("capped spend limit reservation needs this field"),
                        new CappedSpendLimitReservationApprovalLimitRangeRule(5.1, 3831.9),
                        new CappedSpendLimitReservationRequiredCodeRule("capped spend limit reservation needs an entry"),
                        new CappedSpendLimitReservationRatioRangeRule(0.3, 415.9))));
    }
}
