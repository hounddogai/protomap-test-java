package com.acme.finance.investor.allocation.variance;

public final class AllocationNotices {
    private AllocationNotices() {}

    /** Starts a allocation notice in status created. */
    public static AllocationNotice newAllocationNotice(String code, String label) {
        return new AllocationNotice(code, label, 0.0, "", 0, 0, "", "", 0, 0.0, AllocationNoticeStatus.CREATED);
    }
}
