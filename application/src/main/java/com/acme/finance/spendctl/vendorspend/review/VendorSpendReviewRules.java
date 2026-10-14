package com.acme.finance.spendctl.vendorspend.review;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendReviewRules {
    private VendorSpendReviewRules() {}

    public static VendorSpendReviewValidator defaultVendorSpendReviewValidator() {
        return new VendorSpendReviewValidator(
                new ArrayList<>(List.of(
                        new VendorSpendReviewCodeLengthRule(86400),
                        new VendorSpendReviewAttemptsRangeRule(120, 86400),
                        new VendorSpendReviewCodePrefixRule("ACM"))));
    }
}
