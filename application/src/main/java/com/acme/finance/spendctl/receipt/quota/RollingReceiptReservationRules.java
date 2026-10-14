package com.acme.finance.spendctl.receipt.quota;

import java.util.ArrayList;
import java.util.List;

public final class RollingReceiptReservationRules {
    private RollingReceiptReservationRules() {}

    public static RollingReceiptReservationValidator defaultRollingReceiptReservationValidator() {
        return new RollingReceiptReservationValidator(
                new ArrayList<>(List.of(
                        new RollingReceiptReservationTitleLengthRule(64),
                        new RollingReceiptReservationAllowedContactEmailRule(
                                new ArrayList<>(List.of("seasonal", "strict", "weighted"))),
                        new RollingReceiptReservationRequiredTitleRule("rolling receipt reservation needs this field"),
                        new RollingReceiptReservationCodePrefixRule("ACM"),
                        new RollingReceiptReservationAmountRangeRule(8.7, 4717.3))));
    }
}
