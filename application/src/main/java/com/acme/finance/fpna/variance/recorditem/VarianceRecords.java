package com.acme.finance.fpna.variance.recorditem;

public final class VarianceRecords {
    private VarianceRecords() {}

    /** Starts a variance record in status requested. */
    public static VarianceRecord newVarianceRecord(String code, String label) {
        return new VarianceRecord(code, label, 0.0, 0.0, 0.0, 0.0, 0, 0, 0.0, "", VarianceRecordStatus.REQUESTED);
    }
}
