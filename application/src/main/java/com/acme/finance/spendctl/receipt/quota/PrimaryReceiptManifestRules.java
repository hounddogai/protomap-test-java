package com.acme.finance.spendctl.receipt.quota;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryReceiptManifestRules {
    private PrimaryReceiptManifestRules() {}

    public static PrimaryReceiptManifestValidator defaultPrimaryReceiptManifestValidator() {
        return new PrimaryReceiptManifestValidator(
                new ArrayList<>(List.of(
                        new PrimaryReceiptManifestRequiredCodeRule("primary receipt manifest needs an entry"),
                        new PrimaryReceiptManifestRequiredChecksumRule("primary receipt manifest needs this field"),
                        new PrimaryReceiptManifestMaximumRangeRule(7.0, 1586.6),
                        new PrimaryReceiptManifestAllowedCountryRule(new ArrayList<>()),
                        new PrimaryReceiptManifestCodeLengthRule(3600))));
    }
}
