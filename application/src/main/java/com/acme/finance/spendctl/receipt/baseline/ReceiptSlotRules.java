package com.acme.finance.spendctl.receipt.baseline;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptSlotRules {
    private ReceiptSlotRules() {}

    public static ReceiptSlotValidator defaultReceiptSlotValidator() {
        return new ReceiptSlotValidator(
                new ArrayList<>(List.of(
                        new ReceiptSlotBookingDateRangeRule(80, 255),
                        new ReceiptSlotRequiredExternalRefRule("receipt slot needs this field"),
                        new ReceiptSlotExposureRangeRule(7.0, 3409.8),
                        new ReceiptSlotLabelLengthRule(80))));
    }
}
