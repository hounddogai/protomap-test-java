package com.acme.finance.spendctl.vendorspend.request;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendNoticeRules {
    private VendorSpendNoticeRules() {}

    public static VendorSpendNoticeValidator defaultVendorSpendNoticeValidator() {
        return new VendorSpendNoticeValidator(
                new ArrayList<>(List.of(
                        new VendorSpendNoticeLabelLengthRule(120),
                        new VendorSpendNoticeCodeLengthRule(80),
                        new VendorSpendNoticeNameLengthRule(16))));
    }
}
