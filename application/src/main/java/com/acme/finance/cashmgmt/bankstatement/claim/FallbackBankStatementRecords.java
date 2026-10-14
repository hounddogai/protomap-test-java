package com.acme.finance.cashmgmt.bankstatement.claim;

public final class FallbackBankStatementRecords {
    private FallbackBankStatementRecords() {}

    /** Starts a fallback bank statement record in status planned. */
    public static FallbackBankStatementRecord newFallbackBankStatementRecord(String code, String label) {
        return new FallbackBankStatementRecord(code, label, "", "", "", 0, FallbackBankStatementRecordStatus.PLANNED);
    }
}
