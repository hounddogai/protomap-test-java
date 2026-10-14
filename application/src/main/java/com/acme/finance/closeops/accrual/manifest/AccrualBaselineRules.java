package com.acme.finance.closeops.accrual.manifest;

import java.util.ArrayList;
import java.util.List;

public final class AccrualBaselineRules {
    private AccrualBaselineRules() {}

    public static AccrualBaselineValidator defaultAccrualBaselineValidator() {
        return new AccrualBaselineValidator(
                new ArrayList<>(List.of(
                        new AccrualBaselineRequiredSegmentRule("accrual baseline needs this field"),
                        new AccrualBaselineSegmentLengthRule(80),
                        new AccrualBaselineRequiredRegionRule("accrual baseline needs a value"),
                        new AccrualBaselineRegionLengthRule(86400),
                        new AccrualBaselineCodeLengthRule(32),
                        new AccrualBaselineCodePrefixRule("OPS"))));
    }
}
