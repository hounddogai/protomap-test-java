package com.acme.finance.investor.allocation.item;

public final class AllocationItems {
    private AllocationItems() {}

    /** Starts a allocation item in status requested. */
    public static AllocationItem newAllocationItem(String code, String name) {
        return new AllocationItem(code, name, 0, "", 0, 0, AllocationItemStatus.REQUESTED);
    }
}
