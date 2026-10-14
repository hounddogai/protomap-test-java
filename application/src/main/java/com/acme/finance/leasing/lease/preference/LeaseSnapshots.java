package com.acme.finance.leasing.lease.preference;

public final class LeaseSnapshots {
    private LeaseSnapshots() {}

    /** Starts a lease snapshot in status planned. */
    public static LeaseSnapshot newLeaseSnapshot(String code, String name) {
        return new LeaseSnapshot(code, name, false, 0, 0.0, 0.0, 0.0, 0, 0, "", LeaseSnapshotStatus.PLANNED);
    }
}
