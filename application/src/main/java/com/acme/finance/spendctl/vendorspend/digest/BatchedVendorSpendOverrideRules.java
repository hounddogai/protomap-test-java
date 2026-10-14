package com.acme.finance.spendctl.vendorspend.digest;

import java.util.ArrayList;
import java.util.List;

public final class BatchedVendorSpendOverrideRules {
    private BatchedVendorSpendOverrideRules() {}

    public static BatchedVendorSpendOverrideValidator defaultBatchedVendorSpendOverrideValidator() {
        return new BatchedVendorSpendOverrideValidator(
                new ArrayList<>(List.of(
                        new BatchedVendorSpendOverrideLimitRangeRule(32, 32),
                        new BatchedVendorSpendOverrideNameLengthRule(80),
                        new BatchedVendorSpendOverrideCategoryLengthRule(86400),
                        new BatchedVendorSpendOverrideQuantityRangeRule(80, 120))));
    }
}
