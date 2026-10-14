package com.acme.finance.spendctl.vendorspend.schedule;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendScheduleRules {
    private VendorSpendScheduleRules() {}

    public static VendorSpendScheduleValidator defaultVendorSpendScheduleValidator() {
        return new VendorSpendScheduleValidator(
                new ArrayList<>(List.of(
                        new VendorSpendScheduleDescriptionLengthRule(32),
                        new VendorSpendScheduleVisibleGuardRule(1.3),
                        new VendorSpendScheduleCeilingRangeRule(9.6, 1763.6),
                        new VendorSpendScheduleRequiredCodeRule("vendor spend schedule needs an entry"),
                        new VendorSpendScheduleRequiredDescriptionRule("vendor spend schedule needs a value"))));
    }
}
