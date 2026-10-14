package com.acme.finance.leasing.lease.entry;

public final class LeaseEntries {
    private LeaseEntries() {}

    /** Starts a lease entry in status new. */
    public static LeaseEntry newLeaseEntry(String code, String title) {
        return new LeaseEntry(code, title, 0, "", "", false, 0, "", false, 0, 0.0, LeaseEntryStatus.NEW);
    }
}
