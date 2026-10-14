package com.acme.finance.spendctl.receipt.baseline;

import java.util.ArrayList;
import java.util.List;

public final class LegacyReceiptReservationRules {
    private LegacyReceiptReservationRules() {}

    public static LegacyReceiptReservationValidator defaultLegacyReceiptReservationValidator() {
        return new LegacyReceiptReservationValidator(
                new ArrayList<>(List.of(
                        new LegacyReceiptReservationCostRangeRule(9.3, 2914.0),
                        new LegacyReceiptReservationLabelLengthRule(64),
                        new LegacyReceiptReservationLedgerCodeLengthRule(1000))));
    }
}
