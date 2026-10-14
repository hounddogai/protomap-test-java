package com.acme.finance.leasing.rightofuse.exception;

import java.util.ArrayList;

public final class RightOfUseGroups {
    private RightOfUseGroups() {}

    /** Starts a right of use group in status idle. */
    public static RightOfUseGroup newRightOfUseGroup(String code, String label) {
        return new RightOfUseGroup(
                code,
                label,
                0,
                0.0,
                "",
                0.0,
                0.0,
                "",
                new ArrayList<>(),
                "",
                "",
                RightOfUseGroupStatus.IDLE);
    }
}
