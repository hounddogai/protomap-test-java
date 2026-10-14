package com.acme.finance.investor.allocation.pendingallocationadjustment;

import java.util.ArrayList;
import java.util.List;

public final class FallbackAllocationItemRules {
    private FallbackAllocationItemRules() {}

    public static FallbackAllocationItemValidator defaultFallbackAllocationItemValidator() {
        return new FallbackAllocationItemValidator(
                new ArrayList<>(List.of(
                        new FallbackAllocationItemTagsLimitRule(
                                3600,
                                new ArrayList<>(List.of("seasonal", "batched", "adaptive"))),
                        new FallbackAllocationItemAllowedCodeRule(new ArrayList<>(List.of("rolling"))),
                        new FallbackAllocationItemCodeLengthRule(3600),
                        new FallbackAllocationItemRequiredNameRule("fallback allocation item needs an entry"),
                        new FallbackAllocationItemRequiredTimezoneRule("fallback allocation item needs a value"))));
    }
}
