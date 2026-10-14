package com.acme.finance.credit.covenant.covenantrecord;

import java.util.ArrayList;

public final class ManualCovenantRecords {
    private ManualCovenantRecords() {}

    /** Starts a manual covenant record in status planned. */
    public static ManualCovenantRecord newManualCovenantRecord(String code, String title) {
        return new ManualCovenantRecord(
                code,
                title,
                0,
                new ArrayList<>(),
                0,
                0.0,
                0,
                ManualCovenantRecordStatus.PLANNED);
    }
}
