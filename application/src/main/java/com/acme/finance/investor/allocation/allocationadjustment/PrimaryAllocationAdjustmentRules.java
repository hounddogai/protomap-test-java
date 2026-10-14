package com.acme.finance.investor.allocation.allocationadjustment;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryAllocationAdjustmentRules {
    private PrimaryAllocationAdjustmentRules() {}

    public static PrimaryAllocationAdjustmentValidator defaultPrimaryAllocationAdjustmentValidator() {
        return new PrimaryAllocationAdjustmentValidator(
                new ArrayList<>(List.of(
                        new PrimaryAllocationAdjustmentRequiredChannelRule("primary allocation adjustment needs an entry"),
                        new PrimaryAllocationAdjustmentCodeLengthRule(3600),
                        new PrimaryAllocationAdjustmentCodePrefixRule("REF"),
                        new PrimaryAllocationAdjustmentNameLengthRule(255),
                        new PrimaryAllocationAdjustmentAllowedChannelRule(new ArrayList<>()))));
    }
}
