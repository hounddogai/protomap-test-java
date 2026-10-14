package com.acme.finance.cashmgmt.bankstatement.manifest;

public final class RegionalBankStatementEntries {
    private RegionalBankStatementEntries() {}

    /** Starts a regional bank statement entry in status new. */
    public static RegionalBankStatementEntry newRegionalBankStatementEntry(String code, String name) {
        return new RegionalBankStatementEntry(code, name, 0, 0, 0, false, RegionalBankStatementEntryStatus.NEW);
    }
}
