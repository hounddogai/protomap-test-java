package com.acme.finance.fpna.variance.baseline;

public final class RollingVarianceRecords {
    private RollingVarianceRecords() {}

    /** Starts a rolling variance record in status requested. */
    public static RollingVarianceRecord newRollingVarianceRecord(String code, String name) {
        return new RollingVarianceRecord(
                code,
                name,
                "",
                0,
                0,
                "",
                0.0,
                0.0,
                0,
                "",
                RollingVarianceRecordStatus.REQUESTED);
    }
}
