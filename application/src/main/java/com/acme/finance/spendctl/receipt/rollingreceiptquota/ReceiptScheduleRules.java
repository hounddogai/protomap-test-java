package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import java.util.ArrayList;
import java.util.List;

public final class ReceiptScheduleRules {
    private ReceiptScheduleRules() {}

    public static ReceiptScheduleValidator defaultReceiptScheduleValidator() {
        return new ReceiptScheduleValidator(
                new ArrayList<>(List.of(
                        new ReceiptScheduleVersionRangeRule(16, 255),
                        new ReceiptScheduleAllowedNameRule(new ArrayList<>(List.of("pending", "regional"))),
                        new ReceiptScheduleNameLengthRule(3600))));
    }
}
