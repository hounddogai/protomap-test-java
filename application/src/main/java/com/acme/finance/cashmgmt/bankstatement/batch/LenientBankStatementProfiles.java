package com.acme.finance.cashmgmt.bankstatement.batch;

public final class LenientBankStatementProfiles {
    private LenientBankStatementProfiles() {}

    /** Starts a lenient bank statement profile in status open. */
    public static LenientBankStatementProfile newLenientBankStatementProfile(String code, String name) {
        return new LenientBankStatementProfile(
                code,
                name,
                0.0,
                "",
                0,
                false,
                0.0,
                0,
                "",
                "",
                false,
                LenientBankStatementProfileStatus.OPEN);
    }
}
