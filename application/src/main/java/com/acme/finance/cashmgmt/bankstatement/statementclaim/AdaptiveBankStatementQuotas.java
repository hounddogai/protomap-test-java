package com.acme.finance.cashmgmt.bankstatement.statementclaim;

public final class AdaptiveBankStatementQuotas {
    private AdaptiveBankStatementQuotas() {}

    /** Starts a adaptive bank statement quota in status planned. */
    public static AdaptiveBankStatementQuota newAdaptiveBankStatementQuota(String code, String name) {
        return new AdaptiveBankStatementQuota(
                code,
                name,
                0.0,
                "",
                "",
                0,
                "",
                0.0,
                0,
                "",
                AdaptiveBankStatementQuotaStatus.PLANNED);
    }
}
