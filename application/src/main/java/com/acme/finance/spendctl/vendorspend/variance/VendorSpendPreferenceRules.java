package com.acme.finance.spendctl.vendorspend.variance;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendPreferenceRules {
    private VendorSpendPreferenceRules() {}

    public static VendorSpendPreferenceValidator defaultVendorSpendPreferenceValidator() {
        return new VendorSpendPreferenceValidator(
                new ArrayList<>(List.of(
                        new VendorSpendPreferenceWeightRangeRule(2.4, 2359.3),
                        new VendorSpendPreferenceChannelLengthRule(16),
                        new VendorSpendPreferenceCodeLengthRule(80),
                        new VendorSpendPreferenceRequiredNotesRule("vendor spend preference needs an entry"))));
    }
}
