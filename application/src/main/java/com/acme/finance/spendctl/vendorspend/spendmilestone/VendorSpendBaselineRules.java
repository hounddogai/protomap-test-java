package com.acme.finance.spendctl.vendorspend.spendmilestone;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendBaselineRules {
    private VendorSpendBaselineRules() {}

    public static VendorSpendBaselineValidator defaultVendorSpendBaselineValidator() {
        return new VendorSpendBaselineValidator(
                new ArrayList<>(List.of(
                        new VendorSpendBaselineAllowedCodeRule(new ArrayList<>()),
                        new VendorSpendBaselineCapacityRangeRule(255, 86400),
                        new VendorSpendBaselineInterestRateRangeRule(9.5, 1883.5),
                        new VendorSpendBaselineCounterpartyLengthRule(3600),
                        new VendorSpendBaselineCodePrefixRule("REF"),
                        new VendorSpendBaselineScoreRangeRule(4.6, 3439.0))));
    }
}
