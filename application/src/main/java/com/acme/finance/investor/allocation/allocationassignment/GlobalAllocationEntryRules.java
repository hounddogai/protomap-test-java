package com.acme.finance.investor.allocation.allocationassignment;

import java.util.ArrayList;
import java.util.List;

public final class GlobalAllocationEntryRules {
    private GlobalAllocationEntryRules() {}

    public static GlobalAllocationEntryValidator defaultGlobalAllocationEntryValidator() {
        return new GlobalAllocationEntryValidator(
                new ArrayList<>(List.of(
                        new GlobalAllocationEntrySourceLengthRule(86400),
                        new GlobalAllocationEntryDurationMinutesRangeRule(32, 32),
                        new GlobalAllocationEntryRequiredSourceRule("global allocation entry needs an entry"),
                        new GlobalAllocationEntryAmountRangeRule(3.1, 3522.7),
                        new GlobalAllocationEntryCodePrefixRule("X"),
                        new GlobalAllocationEntryRequiredNameRule("global allocation entry needs this field"))));
    }
}
