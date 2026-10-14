package com.acme.finance.taxops.nexus.recorditem;

import java.util.ArrayList;

public final class ManualNexusRecords {
    private ManualNexusRecords() {}

    /** Starts a manual nexus record in status new. */
    public static ManualNexusRecord newManualNexusRecord(String code, String label) {
        return new ManualNexusRecord(code, label, 0, new ArrayList<>(), 0, "", "", ManualNexusRecordStatus.NEW);
    }
}
