package com.acme.finance.cashmgmt.bankstatement.statementoverride;

public final class FallbackBankStatementOverrides {
    private FallbackBankStatementOverrides() {}

    /** Starts a fallback bank statement override in status open. */
    public static FallbackBankStatementOverride newFallbackBankStatementOverride(String code, String name) {
        return new FallbackBankStatementOverride(code, name, "", "", "", 0.0, FallbackBankStatementOverrideStatus.OPEN);
    }
}
