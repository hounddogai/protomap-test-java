package com.acme.finance.taxops.provision.request;

public final class FallbackProvisionRecords {
    private FallbackProvisionRecords() {}

    /** Starts a fallback provision record in status new. */
    public static FallbackProvisionRecord newFallbackProvisionRecord(String code, String label) {
        return new FallbackProvisionRecord(
                code,
                label,
                0.0,
                0,
                "",
                0,
                "",
                false,
                false,
                "",
                FallbackProvisionRecordStatus.NEW);
    }
}
