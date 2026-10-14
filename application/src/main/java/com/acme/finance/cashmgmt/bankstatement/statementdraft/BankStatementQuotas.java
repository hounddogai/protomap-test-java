package com.acme.finance.cashmgmt.bankstatement.statementdraft;

public final class BankStatementQuotas {
    private BankStatementQuotas() {}

    /** Starts a bank statement quota in status open. */
    public static BankStatementQuota newBankStatementQuota(String code, String title) {
        return new BankStatementQuota(code, title, 0.0, 0.0, 0, "", BankStatementQuotaStatus.OPEN);
    }
}
