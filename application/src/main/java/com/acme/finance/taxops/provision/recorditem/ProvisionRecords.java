package com.acme.finance.taxops.provision.recorditem;

public final class ProvisionRecords {
    private ProvisionRecords() {}

    /** Starts a provision record in status new. */
    public static ProvisionRecord newProvisionRecord(String code, String name) {
        return new ProvisionRecord(code, name, 0.0, 0.0, 0, ProvisionRecordStatus.NEW);
    }
}
