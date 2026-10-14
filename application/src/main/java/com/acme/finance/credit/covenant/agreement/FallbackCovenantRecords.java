package com.acme.finance.credit.covenant.agreement;

public final class FallbackCovenantRecords {
    private FallbackCovenantRecords() {}

    /** Starts a fallback covenant record in status draft. */
    public static FallbackCovenantRecord newFallbackCovenantRecord(String code, String title) {
        return new FallbackCovenantRecord(code, title, 0.0, 0.0, 0, 0.0, "", FallbackCovenantRecordStatus.DRAFT);
    }
}
