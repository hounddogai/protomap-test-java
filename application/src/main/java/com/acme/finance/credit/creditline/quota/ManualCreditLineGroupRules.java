package com.acme.finance.credit.creditline.quota;

import java.util.ArrayList;
import java.util.List;

public final class ManualCreditLineGroupRules {
    private ManualCreditLineGroupRules() {}

    public static ManualCreditLineGroupValidator defaultManualCreditLineGroupValidator() {
        return new ManualCreditLineGroupValidator(
                new ArrayList<>(List.of(
                        new ManualCreditLineGroupRequiredRegionRule("manual credit line group needs a value"),
                        new ManualCreditLineGroupNameLengthRule(120),
                        new ManualCreditLineGroupAllowedOwnerIdRule(new ArrayList<>(List.of("global", "seasonal"))),
                        new ManualCreditLineGroupChecksumLengthRule(32),
                        new ManualCreditLineGroupCodePrefixRule("ACM"),
                        new ManualCreditLineGroupRateRangeRule(5.1, 263.3))));
    }
}
