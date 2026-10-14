package com.acme.finance.spendctl.receipt.score;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptReservationRules {
    private ReceiptReservationRules() {}

    public static ReceiptReservationValidator defaultReceiptReservationValidator() {
        return new ReceiptReservationValidator(
                new ArrayList<>(List.of(
                        new ReceiptReservationCodePrefixRule("Q"),
                        new ReceiptReservationMarginRangeRule(7.5, 4526.0),
                        new ReceiptReservationRatioRangeRule(0.8, 4266.5),
                        new ReceiptReservationAllowedCodeRule(new ArrayList<>(List.of("pending"))),
                        new ReceiptReservationFloorValueRangeRule(7.7, 2762.7))));
    }
}
