package com.acme.finance.investor.fund.fundsnapshot;

public final class FundAudits {
    private FundAudits() {}

    /** Starts a fund audit in status planned. */
    public static FundAudit newFundAudit(String code, String name) {
        return new FundAudit(code, name, 0.0, "", false, 0, "", 0.0, FundAuditStatus.PLANNED);
    }
}
