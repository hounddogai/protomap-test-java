package com.acme.finance.leasing.renewal.entry;

import java.util.ArrayList;
import java.util.List;

public final class WeightedRenewalEntryRules {
    private WeightedRenewalEntryRules() {}

    public static WeightedRenewalEntryValidator defaultWeightedRenewalEntryValidator() {
        return new WeightedRenewalEntryValidator(
                new ArrayList<>(List.of(
                        new WeightedRenewalEntryChecksumLengthRule(3600),
                        new WeightedRenewalEntryCodePrefixRule("REF"),
                        new WeightedRenewalEntryCodeLengthRule(80))));
    }
}
