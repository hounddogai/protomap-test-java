package com.acme.finance.leasing.lease.leasepreference;

import java.util.ArrayList;
import java.util.List;

public final class LeasePolicyRules {
    private LeasePolicyRules() {}

    public static LeasePolicyValidator defaultLeasePolicyValidator() {
        return new LeasePolicyValidator(
                new ArrayList<>(List.of(
                        new LeasePolicyRateRangeRule(3.3, 1754.6),
                        new LeasePolicyMarginRangeRule(3.5, 1705.7),
                        new LeasePolicyRequiredNameRule("lease policy needs an entry"),
                        new LeasePolicyDiscountRangeRule(5.6, 4625.6),
                        new LeasePolicyCodeLengthRule(86400))));
    }
}
