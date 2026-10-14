package com.acme.finance.cashmgmt.sweep.overrideitem;

public final class SweepRequests {
    private SweepRequests() {}

    /** Starts a sweep request in status requested. */
    public static SweepRequest newSweepRequest(String code, String title) {
        return new SweepRequest(code, title, 0.0, 0.0, 0, 0.0, 0, "", 0.0, "", SweepRequestStatus.REQUESTED);
    }
}
