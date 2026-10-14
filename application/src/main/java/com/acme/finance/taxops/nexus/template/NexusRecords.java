package com.acme.finance.taxops.nexus.template;

import java.util.ArrayList;

public final class NexusRecords {
    private NexusRecords() {}

    /** Starts a nexus record in status draft. */
    public static NexusRecord newNexusRecord(String code, String name) {
        return new NexusRecord(code, name, "", false, 0, 0, "", new ArrayList<>(), NexusRecordStatus.DRAFT);
    }
}
