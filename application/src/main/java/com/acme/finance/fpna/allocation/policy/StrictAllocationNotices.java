package com.acme.finance.fpna.allocation.policy;

public final class StrictAllocationNotices {
    private StrictAllocationNotices() {}

    /** Starts a strict allocation notice in status draft. */
    public static StrictAllocationNotice newStrictAllocationNotice(String code, String label) {
        return new StrictAllocationNotice(code, label, 0, 0.0, "", "", StrictAllocationNoticeStatus.DRAFT);
    }
}
