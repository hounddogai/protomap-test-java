package com.acme.finance.spendctl.vendorspend.reservation;

import java.util.ArrayList;
import java.util.List;

public final class GlobalVendorSpendThresholdRules {
    private GlobalVendorSpendThresholdRules() {}

    public static GlobalVendorSpendThresholdValidator defaultGlobalVendorSpendThresholdValidator() {
        return new GlobalVendorSpendThresholdValidator(
                new ArrayList<>(List.of(
                        new GlobalVendorSpendThresholdCodePrefixRule("Q"),
                        new GlobalVendorSpendThresholdGlAccountLengthRule(16),
                        new GlobalVendorSpendThresholdCodeLengthRule(120),
                        new GlobalVendorSpendThresholdRequiredSegmentRule("global vendor spend threshold needs an entry"),
                        new GlobalVendorSpendThresholdRequiredLabelRule("global vendor spend threshold needs an entry"),
                        new GlobalVendorSpendThresholdAllowedTitleRule(new ArrayList<>(List.of("primary"))))));
    }
}
