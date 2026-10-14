package com.acme.finance.spendctl.receipt.notice;

import java.util.ArrayList;
import java.util.List;

public final class DefaultReceiptTemplateRules {
    private DefaultReceiptTemplateRules() {}

    public static DefaultReceiptTemplateValidator defaultDefaultReceiptTemplateValidator() {
        return new DefaultReceiptTemplateValidator(
                new ArrayList<>(List.of(
                        new DefaultReceiptTemplateAllowedPhoneRule(new ArrayList<>(List.of("fallback", "lenient"))),
                        new DefaultReceiptTemplateRequiredInvoiceRefRule("default receipt template needs an entry"),
                        new DefaultReceiptTemplateWindowDaysRangeRule(1000, 3600),
                        new DefaultReceiptTemplateRequiredLabelRule("default receipt template needs this field"),
                        new DefaultReceiptTemplatePhoneLengthRule(1000))));
    }
}
