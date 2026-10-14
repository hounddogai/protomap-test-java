package com.acme.finance.spendctl.vendorspend.exception;

import java.util.ArrayList;
import java.util.List;

public final class VendorSpendPolicyRules {
    private VendorSpendPolicyRules() {}

    public static VendorSpendPolicyValidator defaultVendorSpendPolicyValidator() {
        return new VendorSpendPolicyValidator(
                new ArrayList<>(List.of(
                        new VendorSpendPolicyWeightRangeRule(1.3, 396.3),
                        new VendorSpendPolicyAllowedCodeRule(new ArrayList<>(List.of("weighted", "scheduled", "seasonal"))),
                        new VendorSpendPolicyUpdatedAtRangeRule(64, 80),
                        new VendorSpendPolicyTagsLimitRule(80, new ArrayList<>(List.of("manual", "capped", "pending"))),
                        new VendorSpendPolicyRequiredCodeRule("vendor spend policy needs a value"))));
    }
}
