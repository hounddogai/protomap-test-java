package com.acme.finance.leasing.rightofuse.tier;

public final class RightOfUseEntries {
    private RightOfUseEntries() {}

    /** Starts a right of use entry in status requested. */
    public static RightOfUseEntry newRightOfUseEntry(String code, String title) {
        return new RightOfUseEntry(
                code,
                title,
                0.0,
                "",
                0.0,
                0,
                "",
                "",
                0.0,
                "",
                false,
                RightOfUseEntryStatus.REQUESTED);
    }
}
