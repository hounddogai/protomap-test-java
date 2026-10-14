package com.acme.finance.investor.distribution.manifest;

public final class DistributionAudits {
    private DistributionAudits() {}

    /** Starts a distribution audit in status created. */
    public static DistributionAudit newDistributionAudit(String code, String name) {
        return new DistributionAudit(code, name, "", 0.0, 0.0, 0, "", DistributionAuditStatus.CREATED);
    }
}
