package com.acme.finance.spendctl.vendorspend.reservation;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryVendorSpendRollupRules {
    private PrimaryVendorSpendRollupRules() {}

    public static PrimaryVendorSpendRollupValidator defaultPrimaryVendorSpendRollupValidator() {
        return new PrimaryVendorSpendRollupValidator(
                new ArrayList<>(List.of(
                        new PrimaryVendorSpendRollupMaximumRangeRule(5.9, 1233.2),
                        new PrimaryVendorSpendRollupReviewerLengthRule(1000),
                        new PrimaryVendorSpendRollupExternalRefLengthRule(86400),
                        new PrimaryVendorSpendRollupCodePrefixRule("ACM"))));
    }
}
