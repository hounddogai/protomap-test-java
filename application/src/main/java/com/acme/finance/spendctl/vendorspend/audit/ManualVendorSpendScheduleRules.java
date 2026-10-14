package com.acme.finance.spendctl.vendorspend.audit;

import java.util.ArrayList;
import java.util.List;

public final class ManualVendorSpendScheduleRules {
    private ManualVendorSpendScheduleRules() {}

    public static ManualVendorSpendScheduleValidator defaultManualVendorSpendScheduleValidator() {
        return new ManualVendorSpendScheduleValidator(
                new ArrayList<>(List.of(
                        new ManualVendorSpendScheduleRequiredSegmentRule("manual vendor spend schedule needs a value"),
                        new ManualVendorSpendScheduleCodePrefixRule("OPS"),
                        new ManualVendorSpendScheduleCountryLengthRule(64),
                        new ManualVendorSpendScheduleSegmentLengthRule(3600),
                        new ManualVendorSpendScheduleRequiredTitleRule("manual vendor spend schedule needs this field"),
                        new ManualVendorSpendScheduleApprovedGuardRule(9.3))));
    }
}
