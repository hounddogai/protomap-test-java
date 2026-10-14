package com.acme.finance.leasing.paymentschedule.preference;

import java.util.ArrayList;
import java.util.List;

public final class ManualPaymentScheduleEntryRules {
    private ManualPaymentScheduleEntryRules() {}

    public static ManualPaymentScheduleEntryValidator defaultManualPaymentScheduleEntryValidator() {
        return new ManualPaymentScheduleEntryValidator(
                new ArrayList<>(List.of(
                        new ManualPaymentScheduleEntryRequiredCodeRule("manual payment schedule entry needs a value"),
                        new ManualPaymentScheduleEntryLabelLengthRule(86400),
                        new ManualPaymentScheduleEntryInvoiceRefLengthRule(16),
                        new ManualPaymentScheduleEntryCodePrefixRule("OPS"),
                        new ManualPaymentScheduleEntryCodeLengthRule(120))));
    }
}
