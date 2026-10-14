package com.acme.finance.credit.covenant.claim;

import java.util.ArrayList;

public final class CovenantRecords {
    private CovenantRecords() {}

    /** Starts a covenant record in status created. */
    public static CovenantRecord newCovenantRecord(String code, String title) {
        return new CovenantRecord(code, title, "", "", "", new ArrayList<>(), 0.0, CovenantRecordStatus.CREATED);
    }
}
