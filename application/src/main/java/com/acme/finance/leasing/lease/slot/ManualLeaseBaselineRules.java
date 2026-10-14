package com.acme.finance.leasing.lease.slot;

import java.util.ArrayList;
import java.util.List;

public final class ManualLeaseBaselineRules {
    private ManualLeaseBaselineRules() {}

    public static ManualLeaseBaselineValidator defaultManualLeaseBaselineValidator() {
        return new ManualLeaseBaselineValidator(
                new ArrayList<>(List.of(
                        new ManualLeaseBaselineRequiredNameRule("manual lease baseline needs a value"),
                        new ManualLeaseBaselineCodePrefixRule("OPS"),
                        new ManualLeaseBaselineAllowedCodeRule(new ArrayList<>()))));
    }
}
