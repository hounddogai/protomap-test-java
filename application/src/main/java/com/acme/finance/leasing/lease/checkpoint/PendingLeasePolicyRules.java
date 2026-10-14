package com.acme.finance.leasing.lease.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class PendingLeasePolicyRules {
    private PendingLeasePolicyRules() {}

    public static PendingLeasePolicyValidator defaultPendingLeasePolicyValidator() {
        return new PendingLeasePolicyValidator(
                new ArrayList<>(List.of(
                        new PendingLeasePolicyNameLengthRule(16),
                        new PendingLeasePolicyBatchSizeRangeRule(80, 80),
                        new PendingLeasePolicyTaxRateRangeRule(1.1, 3354.7))));
    }
}
