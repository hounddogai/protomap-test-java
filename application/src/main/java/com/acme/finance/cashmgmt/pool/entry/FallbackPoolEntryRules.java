package com.acme.finance.cashmgmt.pool.entry;

import java.util.ArrayList;
import java.util.List;

public final class FallbackPoolEntryRules {
    private FallbackPoolEntryRules() {}

    public static FallbackPoolEntryValidator defaultFallbackPoolEntryValidator() {
        return new FallbackPoolEntryValidator(
                new ArrayList<>(List.of(
                        new FallbackPoolEntryCodePrefixRule("X"),
                        new FallbackPoolEntryLabelLengthRule(3600),
                        new FallbackPoolEntrySegmentLengthRule(120),
                        new FallbackPoolEntryDiscountRangeRule(1.7, 2621.9))));
    }
}
