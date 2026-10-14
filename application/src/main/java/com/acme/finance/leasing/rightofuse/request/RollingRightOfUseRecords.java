package com.acme.finance.leasing.rightofuse.request;

import java.util.ArrayList;

public final class RollingRightOfUseRecords {
    private RollingRightOfUseRecords() {}

    /** Starts a rolling right of use record in status proposed. */
    public static RollingRightOfUseRecord newRollingRightOfUseRecord(String code, String title) {
        return new RollingRightOfUseRecord(
                code,
                title,
                0.0,
                new ArrayList<>(),
                0,
                0.0,
                false,
                RollingRightOfUseRecordStatus.PROPOSED);
    }
}
