package com.acme.finance.cashmgmt.bankstatement.manifest;

public final class ManualBankStatementRollups {
    private ManualBankStatementRollups() {}

    /** Starts a manual bank statement rollup in status new. */
    public static ManualBankStatementRollup newManualBankStatementRollup(String code, String name) {
        return new ManualBankStatementRollup(code, name, "", "", "", 0.0, ManualBankStatementRollupStatus.NEW);
    }
}
