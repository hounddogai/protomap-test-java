package com.acme.finance.cashmgmt.bankstatement.quota;

public final class RegionalBankStatementQuotas {
    private RegionalBankStatementQuotas() {}

    /** Starts a regional bank statement quota in status draft. */
    public static RegionalBankStatementQuota newRegionalBankStatementQuota(String code, String title) {
        return new RegionalBankStatementQuota(code, title, 0.0, "", "", "", 0, RegionalBankStatementQuotaStatus.DRAFT);
    }
}
