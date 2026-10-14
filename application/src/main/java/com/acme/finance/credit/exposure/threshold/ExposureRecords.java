package com.acme.finance.credit.exposure.threshold;

public final class ExposureRecords {
    private ExposureRecords() {}

    /** Starts a exposure record in status idle. */
    public static ExposureRecord newExposureRecord(String code, String label) {
        return new ExposureRecord(code, label, 0.0, 0.0, "", ExposureRecordStatus.IDLE);
    }
}
