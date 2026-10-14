package com.acme.finance.spendctl.receipt.plan;

import java.util.ArrayList;
import java.util.List;

public final class GlobalReceiptReservationRules {
    private GlobalReceiptReservationRules() {}

    public static GlobalReceiptReservationValidator defaultGlobalReceiptReservationValidator() {
        return new GlobalReceiptReservationValidator(
                new ArrayList<>(List.of(
                        new GlobalReceiptReservationCodeLengthRule(1000),
                        new GlobalReceiptReservationArchivedGuardRule(7.8),
                        new GlobalReceiptReservationAllowedCodeRule(new ArrayList<>(List.of("rolling"))),
                        new GlobalReceiptReservationInterestRateRangeRule(6.4, 1671.5),
                        new GlobalReceiptReservationRequiredLedgerCodeRule("global receipt reservation needs a value"))));
    }
}
