package com.acme.finance.spendctl.vendorspend.request;

import java.util.ArrayList;
import java.util.List;

public final class SeasonalVendorSpendScheduleRules {
    private SeasonalVendorSpendScheduleRules() {}

    public static SeasonalVendorSpendScheduleValidator defaultSeasonalVendorSpendScheduleValidator() {
        return new SeasonalVendorSpendScheduleValidator(
                new ArrayList<>(List.of(
                        new SeasonalVendorSpendScheduleRequiredNameRule("seasonal vendor spend schedule needs this field"),
                        new SeasonalVendorSpendScheduleApprovalLimitRangeRule(7.5, 1325.1),
                        new SeasonalVendorSpendScheduleNameLengthRule(120))));
    }
}
