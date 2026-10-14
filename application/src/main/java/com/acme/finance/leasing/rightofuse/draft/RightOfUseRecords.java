package com.acme.finance.leasing.rightofuse.draft;

import java.util.HashMap;

public final class RightOfUseRecords {
    private RightOfUseRecords() {}

    /** Starts a right of use record in status planned. */
    public static RightOfUseRecord newRightOfUseRecord(String code, String label) {
        return new RightOfUseRecord(code, label, "", 0.0, 0, new HashMap<>(), 0.0, RightOfUseRecordStatus.PLANNED);
    }
}
