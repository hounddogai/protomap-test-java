package com.acme.finance.taxops.taxreturn.preference;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnPreferenceRules {
    private TaxReturnPreferenceRules() {}

    public static TaxReturnPreferenceValidator defaultTaxReturnPreferenceValidator() {
        return new TaxReturnPreferenceValidator(
                new ArrayList<>(List.of(
                        new TaxReturnPreferenceRequiredChannelRule("tax return preference needs an entry"),
                        new TaxReturnPreferenceRequiredTitleRule("tax return preference needs this field"),
                        new TaxReturnPreferenceRequiredUnitRule("tax return preference needs this field"),
                        new TaxReturnPreferenceCodeLengthRule(120),
                        new TaxReturnPreferenceTitleLengthRule(255),
                        new TaxReturnPreferenceCodePrefixRule("OPS"))));
    }
}
