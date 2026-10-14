package com.acme.finance.credit.covenant.recorditem;

import java.util.ArrayList;

public final class LegacyCovenantRecords {
    private LegacyCovenantRecords() {}

    /** Starts a legacy covenant record in status proposed. */
    public static LegacyCovenantRecord newLegacyCovenantRecord(String code, String title) {
        return new LegacyCovenantRecord(
                code,
                title,
                0.0,
                0.0,
                "",
                new ArrayList<>(),
                LegacyCovenantRecordStatus.PROPOSED);
    }
}
