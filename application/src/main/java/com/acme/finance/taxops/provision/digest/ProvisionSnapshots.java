package com.acme.finance.taxops.provision.digest;

public final class ProvisionSnapshots {
    private ProvisionSnapshots() {}

    /** Starts a provision snapshot in status idle. */
    public static ProvisionSnapshot newProvisionSnapshot(String code, String label) {
        return new ProvisionSnapshot(code, label, 0, 0, 0, 0, 0, 0.0, 0.0, "", 0.0, ProvisionSnapshotStatus.IDLE);
    }
}
