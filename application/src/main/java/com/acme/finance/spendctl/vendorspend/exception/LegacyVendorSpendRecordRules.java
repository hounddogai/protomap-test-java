package com.acme.finance.spendctl.vendorspend.exception;

import java.util.ArrayList;
import java.util.List;

public final class LegacyVendorSpendRecordRules {
    private LegacyVendorSpendRecordRules() {}

    public static LegacyVendorSpendRecordValidator defaultLegacyVendorSpendRecordValidator() {
        return new LegacyVendorSpendRecordValidator(
                new ArrayList<>(List.of(
                        new LegacyVendorSpendRecordRequiredCodeRule("legacy vendor spend record needs an entry"),
                        new LegacyVendorSpendRecordRequiredTimezoneRule("legacy vendor spend record needs this field"),
                        new LegacyVendorSpendRecordRequiredDescriptionRule("legacy vendor spend record needs this field"),
                        new LegacyVendorSpendRecordAllowedDescriptionRule(new ArrayList<>(List.of("tiered"))),
                        new LegacyVendorSpendRecordCodePrefixRule("REF"))));
    }
}
