package com.acme.finance.credit.exposure.variance;

public final class CappedExposureRecords {
    private CappedExposureRecords() {}

    /** Starts a capped exposure record in status open. */
    public static CappedExposureRecord newCappedExposureRecord(String code, String name) {
        return new CappedExposureRecord(code, name, 0.0, "", "", 0.0, "", CappedExposureRecordStatus.OPEN);
    }
}
