package com.acme.finance.investor.nav.proposal;

import java.util.HashMap;

public final class NavRecords {
    private NavRecords() {}

    /** Starts a nav record in status created. */
    public static NavRecord newNavRecord(String code, String label) {
        return new NavRecord(code, label, 0.0, 0.0, 0, 0.0, new HashMap<>(), 0.0, NavRecordStatus.CREATED);
    }
}
