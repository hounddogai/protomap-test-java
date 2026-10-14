package com.acme.finance.cashmgmt.bankstatement.agreement;

public final class FallbackBankStatementRequests {
    private FallbackBankStatementRequests() {}

    /** Starts a fallback bank statement request in status proposed. */
    public static FallbackBankStatementRequest newFallbackBankStatementRequest(String code, String name) {
        return new FallbackBankStatementRequest(code, name, "", "", 0, "", FallbackBankStatementRequestStatus.PROPOSED);
    }
}
