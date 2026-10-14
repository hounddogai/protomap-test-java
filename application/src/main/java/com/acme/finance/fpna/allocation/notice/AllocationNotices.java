package com.acme.finance.fpna.allocation.notice;

public final class AllocationNotices {
    private AllocationNotices() {}

    /** Starts a allocation notice in status proposed. */
    public static AllocationNotice newAllocationNotice(String code, String title) {
        return new AllocationNotice(code, title, 0.0, "", "", 0, AllocationNoticeStatus.PROPOSED);
    }
}
