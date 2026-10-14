package com.acme.finance.investor.allocation.pendingallocationadjustment;

import java.util.ArrayList;
import java.util.HashMap;

public final class FallbackAllocationItems {
    private FallbackAllocationItems() {}

    /** Starts a fallback allocation item in status open. */
    public static FallbackAllocationItem newFallbackAllocationItem(String code, String name) {
        return new FallbackAllocationItem(
                code,
                name,
                0.0,
                new ArrayList<>(),
                0.0,
                new HashMap<>(),
                0,
                "",
                0,
                FallbackAllocationItemStatus.OPEN);
    }
}
